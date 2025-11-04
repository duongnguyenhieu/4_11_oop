public class Main {
    public static void main(String[] args) {
        ListSortable<Thesis<Student, Person>> dsKLTN = new ListSortable<>();

        Student s1 = new Student("24020497", "Dương Nguyễn Hiếu", "24020497@vnu.edu.vn");
        Teacher t1 = new Teacher("GV01", "Le Thi B", "b@vnu.edu.vn", "Full Professor");
        Thesis<Student, Person> kl1 = new Thesis<>("Systems on Chip for FSO", s1, t1);

        Student s2 = new Student("24020555", "Tran Van C", "24020555@vnu.edu.vn");
        Advisor a1 = new Advisor("Pham Minh D", "d@company.com");
        Thesis<Student, Person> kl2 = new Thesis<>("Blockchain Applications", s2, a1);

        Student s3 = new Student("23020666", "Le Thi E", "23020666@vnu.edu.vn");
        Teacher t2 = new Teacher("GV02", "Nguyen Van F", "f@vnu.edu.vn", "Associate Professor");
        Thesis<Student, Person> kl3 = new Thesis<>("Computer Vision", s3, t2);

        // Thêm vào danh sách
        dsKLTN.add(kl1);
        dsKLTN.add(kl2);
        dsKLTN.add(kl3);
        // Sắp xếp theo tên đề tài
        dsKLTN.sort();
        //In ra
        dsKLTN.print();
    }
}
