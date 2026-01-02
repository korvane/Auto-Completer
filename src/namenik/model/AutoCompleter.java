/*
 * Course: CSC-1120 - 131
 * Lab 8 - Auto Complete
 * TestSuite
 * Name: korvan nameni
 * Last Updated: 12/1/25
 */

package namenik.model;


/**
 * autocompleter
 */
public interface AutoCompleter { /*@SuppressWarnings("checkstyle:Indentation")*/

    /**
     * add
     * @param word word
     * @return true
     */
    boolean add(String word);

    /**
     * size
     * @return size int
     */
    int size();

    /**
     * exactmatch
     * @param target target
     * @return boolean is exact match
     */
    boolean exactMatch(String target);

    /**
     * all matches that begin with prefix
     * @param prefix prefix
     * @return array of all matches
     */
    String[] allMatches(String prefix);

    /**
     * get backing class
     * @return string
     */
    String getBackingClass();

    /**
     * format
     * @param nanoseconds nanoseconds
     * @return String with formal size
     * @throws IllegalArgumentException illegalargumentexception
     */
    static String format(long nanoseconds) throws IllegalArgumentException{
        if(nanoseconds < 0){
            throw new IllegalArgumentException("enter a number greater than 0.");
        }
        String ret = "";



        long[] metricz = new long[] {
                86_400_000_000_000L,
                3_600_000_000_000L,
                60_000_000_000L,
                1000000000L,
                1000000L,
                1000L,
                1L};
        String[] namez = new String[] {
                " days ",
                " hours ",
                " minutes ",
                " seconds ",
                " milliseconds ",
                " microseconds ",
                " nanoseconds "
        };
        int[] metrics = new int[namez.length];
        final double ten = 10.0;
        for(int i = 0; i < metricz.length; i++){
            metrics[i] = (int)(nanoseconds/metricz[i]);
            double pos = (double)nanoseconds/metricz[i];
            nanoseconds %= metricz[i];
            if(metrics[i] != 0 || i == metrics.length-1) {
                if(metrics[i] == 1){
                    return (Math.round(pos * ten) / ten) +
                            namez[i].substring(0, namez[i].length()-2) + "(s)";
                } else{
                    if(metrics[i]!=0) {

                        return (Math.round(pos * ten) / ten) +
                                namez[i].substring(0, namez[i].length()-2) + "(s)";
                    }
                }
            }
        }
        return ret.strip();
    }

}
