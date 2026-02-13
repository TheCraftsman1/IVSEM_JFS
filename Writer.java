class Pen {
    void write() {
        System.out.println("Writing.....");

    }
}

class Writer {
    void usePen(Pen p) {
        p.write();
    }

}

class MainWriter {
    public static void main(String[] args) {
        Pen pen = new Pen();
        Writer w = new Writer();
        w.usePen(pen);
    }

}
