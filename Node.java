class Node {
    String kodeBuku, judul, penulis;
    Node next;

    Node(String kode, String judul, String penulis) {
        this.kodeBuku = kode;
        this.judul = judul;
        this.penulis = penulis;
        this.next = null;
    }
}