/*
 * Course: CSC-1120 - 131
 * Lab 8 - Auto Complete
 * TestSuite
 * Name: korvan nameni
 * Last Updated: 12/2/25
 */
package namenik.gui;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.TreeSet;

import namenik.model.Trie;
import namenik.model.UnorderedList;
import namenik.model.OrderedList;
import namenik.model.BinarySearchTree;
import namenik.model.AutoCompleter;

/**
 * Controller
 */
public class Controller {

    @FXML private ChoiceBox<String> cbox;
    @FXML private TextField search;
    @FXML private TextField ul1;
    @FXML private TextField ul2;
    @FXML private TextField sl1;
    @FXML private TextField sl2;
    @FXML private TextField bst1;
    @FXML private TextField bst2;
    @FXML private ListView<String> listView;
    @FXML private TextField trieExact;
    @FXML private TextField trieAll;
    private Path pCur;
    private char unordered;
    private char ordered;

    /**
     * Initialize
     * @throws IllegalArgumentException IllegalArgumentException
     * @throws FileNotFoundException FileNotFoundException
     */
    @FXML
    public void initialize() throws IllegalArgumentException, FileNotFoundException {
        try {
            File f = new File("data");
            if(!f.isDirectory()) {
                throw new FileNotFoundException();
            }
            File[] l = f.listFiles();
            if(l == null) {
                throw new IllegalArgumentException();
            }
            String[] p = new String[l.length];
            for (int i = 0; i < l.length; i++) {
                p[i] = l[i].getName();
            }
            cbox.setItems(FXCollections.observableList(Arrays.asList(p)));

            unordered = 'a';
            ordered = 'l';
        } catch(IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("IllegalArgumentException");
            alert.setContentText("please place your text files into the \"data\"folder.");
            alert.showAndWait();
        } catch(FileNotFoundException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("FileNotFoundException");
            alert.setContentText(
                    "please place your \"data\" folder into the root of your project.");
            alert.showAndWait();
        }
    }

    /**
     * Handle the choice box in the top left corner.
     */
    @FXML
    public void handlecbox() {
        String st = cbox.getValue();
        pCur = Paths.get("data", st);
        handleSearch();
    }


    /**
     * handleSearch
     * @throws NullPointerException NullPointerException
     */
    @FXML
    public void handleSearch() throws NullPointerException {
        try {

            String str = search.getText();
            Scanner s = new Scanner(pCur);

            ArrayList<String> st = new ArrayList<>();
            LinkedList<String> sta = new LinkedList<>();
            TreeSet<String> sty = new TreeSet<>();
            Trie trie = new Trie();

            while (s.hasNext()) {
                String g = s.nextLine();
                st.add(g);
                sta.add(g);
                sty.add(g);
                trie.add(g);
            }

            if (st.isEmpty()) {
                listView.getItems().clear();
            } else {
                listView.setItems(FXCollections.observableList(st));
            }

            //fill in boxes
            String[] ret;
            String[] ret2;
            if (unordered == 'a') {
                UnorderedList laa = new UnorderedList(st);

                ret = boxes(laa, str);
            } else {
                UnorderedList laa = new UnorderedList(sta);
                ret = boxes(laa, str);
            }
            if (ordered == 'a') {
                OrderedList laa = new OrderedList(st);
                ret2 = boxes(laa, str);
            } else {
                OrderedList laa = new OrderedList(sta);
                ret2 = boxes(laa, str);
            }
            ul1.setText(ret[0]);
            ul2.setText(ret[1]);
            sl1.setText(ret2[0]);
            sl2.setText(ret2[1]);

            //binary search tree
            BinarySearchTree laa = new BinarySearchTree(sty);
            String[] ret3 = boxes(laa, str);
            bst1.setText(ret3[0]);
            bst2.setText(ret3[1]);

            //trie
            String[] ret4 = boxes(trie, str);
            trieExact.setText(ret4[0]);
            trieAll .setText(ret4[1]);

        } catch(NullPointerException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("please select a file.");
            alert.showAndWait();
            search.clear();
        } catch(IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("IO exception.");
            alert.setContentText("please remove the non-text file from your \"data\" folder.");
            alert.showAndWait();
        }
    }

    private String[] boxes(UnorderedList laa, String target) {
        long[] ret = new long[2];
        long time = System.nanoTime();
        laa.exactMatch(target);
        ret[0] = System.nanoTime() - time;
        time = System.nanoTime();
        laa.allMatches(target);
        ret[1] = System.nanoTime() - time;
        return new String[] {
                AutoCompleter.format(ret[0]), AutoCompleter.format(ret[1])
        };
    }
    private String[] boxes(OrderedList laa, String target) {
        long[] ret = new long[2];
        long time = System.nanoTime();
        laa.exactMatch(target);
        ret[0] = System.nanoTime() - time;
        time = System.nanoTime();
        laa.allMatches(target);
        ret[1] = System.nanoTime() - time;
        String[] tmp = laa.allMatches(target);
        listView.setItems(FXCollections.observableList(Arrays.asList(tmp)));
        return new String[] {
                AutoCompleter.format(ret[0]), AutoCompleter.format(ret[1])
        };
    }

    /**
     * Fill in text boxes on the bottom right with their respective runtimes
     * @param laa BinarySearchTree
     * @param target target
     * @return ret
     */
    private String[] boxes(BinarySearchTree laa, String target) {
        long[] ret = new long[2];
        long time = System.nanoTime();
        laa.exactMatch(target);
        ret[0] = System.nanoTime() - time;

        time = System.nanoTime();
        laa.allMatches(target);
        ret[1] = System.nanoTime() - time;
        return new String[] {
                AutoCompleter.format(ret[0]), AutoCompleter.format(ret[1])
        };
    }

    private String[] boxes(Trie laa, String target) {
        long[] ret = new long[2];
        long time = System.nanoTime();
        laa.exactMatch(target);
        ret[0] = System.nanoTime() - time;
        time = System.nanoTime();
        laa.allMatches(target);
        ret[1] = System.nanoTime() - time;
        return new String[] {
                AutoCompleter.format(ret[0]), AutoCompleter.format(ret[1])
        };
    }

    /**
     * handle switching between linked list (ll) and arraylist (al)
     * @param a ActionEvent
     * @throws NullPointerException NullPointerException
     */
    @FXML
    public void handleClicked(MouseEvent a) throws NullPointerException {
        Object b = a.getSource();
        if(((Label) b).getId().equals("al1")) {
            unordered = 'a';
        }
        if(((Label) b).getId().equals("al2")) {
            ordered = 'a';
        }
        if(((Label) b).getId().equals("ll1")) {
            unordered = 'l';
        }
        if(((Label) b).getId().equals("ll2")) {
            ordered = 'l';
        }
        handleSearch();
    }


}
