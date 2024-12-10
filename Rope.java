import java.util.HashMap;

public final class Rope {
    /**
     * These instance variables are declared final to make the Rope
     * data structure immutable, ie. they can't be changed after they've
     * been assigned once in the constructor.
     */
    public final String data;
    public final Rope left;
    public final Rope right;
    public final int weight;

    /**
     * Create leaf Rope from string data
     * Data cannot be null and cannot be the empty string
     */
    public Rope(String data) {
        // TODO - your code here
        // replace these initializers
        this.data = data;
        this.left = null;
        this.right = null;
        this.weight = data.length();
        //System.out.println(data + ":" + data.length());
    }

    /**
     * Create Rope from left and right ropes.
     * The Rope weight is the weight of the left rope.
     * Left and right ropes cannot be null.
     */
    public Rope(Rope left, Rope right) {
        // TODO - your code here
        // replace these initializers
        this.data = null;
        this.left = left;
        this.right = right;
        this.weight = left.totalWeight();
        //System.out.println("weight" + ":" + left.weight);

    }

    /**
     * Print the rope out. Useful for debugging
     */
    public String toString() {
        String leftString = "";
        if (left != null) {
            leftString = left.toString();
        }
        String rightString = "";
        if (right != null) {
            rightString = left.toString();
        }
        return "(" + weight + "," + data + ",(" + leftString + "),"
            + "(" + rightString + ")";
    }

    /**
     * Return the total weight of the rope from
     * both the left and right ropes
     */
    public int totalWeight() {
        // TODO - your code here
        if (isLeaf()) {
            return data.length();
        }
        int totalWeight = 0;
        return postOrderTrav(totalWeight);
    }

    /**
     * Post order traversal of a given rope
     */
    public int postOrderTrav(int totalWeight) {
        if (isLeaf()) {
            return (totalWeight += weight);

        }
        return left.postOrderTrav(totalWeight) + right.postOrderTrav(totalWeight);
    }

    /**
     * Returning a leaf rope given i
     */
    public Rope ropeAt(int i) {
        // TODO - your code here
        if (isLeaf()) {
            return this;
        } else if (i < weight) {
            return left.ropeAt(i);
        } else {
            return right.ropeAt(i - weight);
        }
    }

    /**
     * Concatenate this rope with another by creating a parent
     * rope node and adding this and other as children.
     * Concatenating a null rope has no effect.
     */
    public Rope concat(Rope other) {
        // TODO - your code here
        if (other == null) {
            return this;
        }
        return new Rope(this, other);
    }

    /**
     * Add a word by creating a rope and concatenating with this rope.
     * This is a convenience wrapper over the concat function.
     */
    public Rope add(String data) {
        // TODO - your code here
        Rope r = new Rope(data);
        return this.concat(r);
    }

    /**
     * Return true if this node is a leaf node, false otherwise
     */
    public boolean isLeaf() {
        // TODO - your code here
        if (data != null) {
            return true;
        }
        return false;
    }

    /**
     * Find the char at a particular node
     */
    public char charAt(int i) {
        // TODO - your code here
        if (isLeaf()) {
            return data.charAt(i);
        } else if (i < weight) {
            return left.charAt(i);
        } else {
            return right.charAt(i - weight);
        }
    }

    /**
     * Return this node as a string by accumulating the data
     * from left and right ropes.
     */
    public String collect() {
        if (isLeaf()) {
            return data;
        } else {
            return left.collect() + right.collect();
        }

    }

    /**
     * Return the tail of this rope at index i to the end of the rope.
     * E.g If the rope is "firefly", then the tail of the rope at
     * index 2 would return the rope "refly"
     */
    public Rope tail(int i) {
        // TODO - your code here
        if (i == 0) {
            return this;
        }

        if (isLeaf()) {
            String collectLeaf = collect();
            if (i >= collectLeaf.length()) {
                return null;
            }
            if (i == 0) {
                return this;
            }
            return new Rope(collectLeaf.substring(i));

        } else if (left != null && i < weight) {

            return ((left.tail(i)).concat(right));

        } else {
            return (right.tail(i - weight));
        }
    }

    /**
     * head of rope from index 0 up to but not including i.
     * E.g. If the rope is "firefly", then head of the rope at
     * index 2 would return the rope "fi"
     */
    public Rope head(int i) {
        // TODO - your code here\
        if (i >= collect().length()) {
            return this;
        }

        if (i == 0) {
            return null;
        }

        if (isLeaf()) {
            String collectLeaf = collect();
            if (i == 0) {
                return null;
            }
            if (i >= collect().length()) {
                return this;
            }
            return new Rope(collectLeaf.substring(0, i));

        } else if (left != null && i < weight) {

            return ((left.head(i)));

        } else {
            return left.head(i).concat(right.head(i - weight));
        }
    }

    /**
     * Return the sub rope from index start up to but not including end.
     * This is a wrapper around the head and tail functions.
     */
    public Rope subrope(int start, int end) {
        // TODO - your code here
        Rope newRope = this.head(end);
        Rope newNewRope = newRope.tail(start);
        return newNewRope;
    }

    /**
     * Delete a character from this rope at index i.
     * E.g If the rope is "firefly", then deleting the rope at
     * index 2 would return the rope "fiefly".
     * Deleting can result in a null rope if there is only one character
     * and it gets deleted.
     */
    public Rope delete(int i) {
        // TODO - your code here
        if (isLeaf()) {
            if (data.length() == 1) {
                return null;
            } else {
                String newData = data;
                StringBuilder b = new StringBuilder(newData);
                b.deleteCharAt(i);
                return new Rope(b.toString());
            }

        } else if (left != null && i < weight) {
            return ((left.delete(i)).concat(right));

        } else {
            return left.concat(right.delete(i - weight));
        }
    }

    /**
     * Insert a rope at index i
     */
    public Rope insert(Rope other, int i) {
        if (isLeaf()) {
            if (i == weight) {
                return this.concat(other);
            } else if (i == 0) {
                return other.concat(this);
            } else {
                return (this.head(i).concat(other)).concat(this.tail(i));
            }

        } else if (left != null && i <= weight) {
            return ((left.insert(other, i)).concat(right));

        } else {
            return left.concat(right.insert(other, i - weight));
        }

    }

    /**
     * Reduce the rope to its most space efficient form
     */
    public Rope reduce() {
        HashMap<String, Rope> map = new HashMap<String, Rope>();
        return reduceHelper(this, map);
    }

    public Rope reduceHelper(Rope rope, HashMap<String, Rope> map) {
        if (rope.isLeaf()) {

            if (!map.containsKey(rope.data)) {
                map.put(rope.data, rope);
                return rope;
            } else {
                return map.get(rope.data);
            }
        }
        return reduceHelper(rope.left, map).concat(reduceHelper(rope.right, map));
    }
    
    public static void main(String[] args) {
        Rope left = new Rope("firefly"); //firefly
        Rope right = new Rope("serenity"); //serenity
        Rope rope = new Rope(left, right);
        Rope moreRope = new Rope("Whedon"); //Whedon
        Rope result = new Rope(rope, moreRope);
        Rope n = new Rope("LFMAO");
        System.out.println(result.insert(n, 21).collect());
        //System.out.println(result.reduce().collect());

    }
}
