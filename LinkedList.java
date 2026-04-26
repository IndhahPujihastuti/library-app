class LinkedList {
    Node head;

    // Tambah di akhir
    void tambah(String kode, String judul, String penulis) {
        Node newNode = new Node(kode, judul, penulis);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        System.out.println("Data berhasil ditambahkan!");
    }

    // Hapus terakhir
    void hapus() {
        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }

        if (head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }
        System.out.println("Data terakhir berhasil dihapus.");
    }

    // Cari buku
    void cari(String kode) {
        Node temp = head;
        while (temp != null) {
            if (temp.kodeBuku.equals(kode)) {
                System.out.println("Ditemukan!");
                System.out.println("Kode: " + temp.kodeBuku);
                System.out.println("Judul: " + temp.judul);
                System.out.println("Penulis: " + temp.penulis);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Buku tidak ditemukan.");
    }

    // Tampilkan semua
    void tampil() {
        Node temp = head;
        int count = 0;

        System.out.println("Daftar Buku:");
        while (temp != null) {
            System.out.println("Kode: " + temp.kodeBuku +
                    " | Judul: " + temp.judul +
                    " | Penulis: " + temp.penulis);
            temp = temp.next;
            count++;
        }
        System.out.println("Total Buku: " + count);
    }
}