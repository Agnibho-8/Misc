package _enum;

class Robot { //2069. Walking Robot Simulation II
    private final int width;
    private final int height;
    private final int perimeter;
    private long walked;   // total steps taken

    public Robot(int width, int height) {
        this.width = width;
        this.height = height;
        this.perimeter = 2 * (width + height) - 4;
        this.walked = 0;
    }

    public void step(int num) {
        walked += num;
    }

    public int[] getPos() {
        if (walked == 0) {
            return new int[]{0, 0};
        }

        long t = walked % perimeter;
        if (t == 0) {
            t = perimeter;
        }

        int w = width - 1;
        int h = height - 1;

        if (t <= w) {
            return new int[]{(int)t, 0};
        }

        t -= w;
        if (t <= h) {
            return new int[]{w, (int)t};
        }

        t -= h;
        if (t <= w) {
            return new int[]{w - (int)t, h};
        }

        t -= w;
        return new int[]{0, h - (int)t};
    }

    public String getDir() {
        if (walked == 0) {
            return "East";
        }

        long t = walked % perimeter;
        if (t == 0) {
            return "South";
        }

        int w = width - 1;
        int h = height - 1;

        if (t <= w) {
            return "East";
        }

        if (t <= w + h) {
            return "North";
        }

        if (t <= 2 * w + h) {
            return "West";
        }
        return "South";
    }
}

/**
 * Your Robot object will be instantiated and called as such:
 * Robot obj = new Robot(width, height);
 * obj.step(num);
 * int[] param_2 = obj.getPos();
 * String param_3 = obj.getDir();
 */