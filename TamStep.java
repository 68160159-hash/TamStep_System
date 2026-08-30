import java.util.Scanner;

/*** โครงสร้างโหนด (Node) สำหรับเก็บข้อมูลงานแต่ละรายการใน Linked List ***/
class Node {
    int id;          // รหัสอ้างอิงของงาน (Unique ID)
    String title;    // ชื่องาน
    int priority;    // ระดับความสำคัญ (1-5)
    Node next;       // ตัวชี้ไปยังโหนดถัดไป

    /*** Constructor สำหรับกำหนดค่าเริ่มต้นให้กับโหนด ***/
    Node(int id, String title, int priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.next = null; // เริ่มต้นยังไม่เชื่อมกับโหนดใด
    }
}

/*** คลาสหลักจัดการรายการงาน (Task Management System) ***/
public class TamStep {
    Node head;      // ตัวชี้ไปยังงานแรกในรายการที่ต้องทำ (เรียงตาม Priority)
    Node doneHead;  // ตัวชี้ไปยังงานแรกในรายการที่ทำเสร็จแล้ว
    int autoId = 1; // ตัวรัน ID รหัสงานแมตช์อัตโนมัติ

    /*** เพิ่มงานใหม่เข้า Singly Linked List โดยเรียงลำดับตาม Priority (มากไปน้อย) * หาก Priority เท่ากัน งานที่เพิ่มมาก่อนจะอยู่ด้านหน้า ***/
    void add(String title, int priority) {
        Node newNode = new Node(autoId++, title, priority);

        // กรณีที่ 1: รายการยังว่างอยู่ หรือ งานใหม่มี Priority สูงกว่างานแรก (head)
        if (head == null || priority > head.priority) {
            newNode.next = head; // ต่อโหนดใหม่เข้าด้านหน้า head เดิม
            head = newNode;      // เปลี่ยน head ให้ชี้มาที่โหนดใหม่
            return;
        }

        // กรณีที่ 2: แทรกตรงกลางหรือท้ายรายการ
        // วนลูปหาตำแหน่งที่โหนดถัดไปมี Priority น้อยกว่า Priority ของโหนดใหม่
        Node cur = head;
        while (cur.next != null && cur.next.priority >= priority) {
            cur = cur.next;
        }

        // เชื่อมสาย Linked List แทรกโหนดใหม่เข้าไป
        newNode.next = cur.next;
        cur.next = newNode;
    }

    /*** ย้ายงานตาม ID จาก head (งานค้าง) ไปไว้ใน doneHead (งานที่เสร็จแล้ว) ***/
    void complete(int id) {
        if (head == null) return;
        Node target = null; // สำหรับเก็บโหนดที่ต้องการย้าย

        // กรณีที่ 1: งานที่ต้องการเคลียร์อยู่ที่ head (งานแรก)
        if (head.id == id) {
            target = head;
            head = head.next; // ขยับ head ไปโหนดถัดไป
        }
        // กรณีที่ 2: ค้นหางานในลำดับถัดๆ ไป
        else {
            Node cur = head;
            while (cur.next != null && cur.next.id != id) {
                cur = cur.next;
            }
            // หากพบ ID ที่ตรงกัน
            if (cur.next != null) {
                target = cur.next;
                cur.next = cur.next.next; // ตัดโหนดออกจาก Linked List
            }
        }

        // ถ้านำโหนดออกมาได้ ให้นำไปต่อท้ายรายการ doneHead
        if (target != null) {
            target.next = null; // ตัดการเชื่อมโยงเดิมออกก่อน

            if (doneHead == null) {
                doneHead = target; // ถ้าย้อนยังไม่มีงานเสร็จ ให้เป็นโหนดแรกของ doneHead
            } else {
                // วนลูปไปจนถึงโหนดสุดท้ายของ doneHead แล้วนำ target ไปต่อท้าย
                Node curDone = doneHead;
                while (curDone.next != null) {
                    curDone = curDone.next;
                }
                curDone.next = target;
            }
            System.out.println("-> เคลียร์งาน ID [" + id + "] เรียบร้อย!");
        } else {
            System.out.println("-> ไม่พบบันทึกงาน ID [" + id + "]");
        }
    }

    /*** แสดงรายการงานที่ยังไม่ได้ทำ เรียงตามลำดับ Priority ***/
    void show() {
        System.out.println("\n--- TamStep Tasks ---");
        if (head == null) {
            System.out.println("ไม่มีงานค้าง!");
            return;
        }
        // วนลูปท่องเข้าไปใน Linked List (Traversal) เพื่อพิมพ์ข้อมูล
        for (Node cur = head; cur != null; cur = cur.next) {
            System.out.println("[" + cur.id + "] (ความสำคัญ: " + cur.priority + ") " + cur.title);
        }
    }

    /*** แสดงสรุปภาพรวมทั้งหมดก่อนจบโปรแกรม ***/
    void showSummary() {
        System.out.println("\n========================================");
        System.out.println("         สรุปผลการทำงานวันนี้");
        System.out.println("========================================");

        // 1. แสดงรายการงานที่เสร็จแล้ว
        System.out.println("งานที่ทำเสร็จแล้ว :");
        if (doneHead == null) {
            System.out.println("  - ไม่มี");
        } else {
            for (Node cur = doneHead; cur != null; cur = cur.next) {
                System.out.println("  ✓ [" + cur.id + "] " + cur.title);
            }
        }

        // 2. แสดงรายการงานที่ยังค้างอยู่
        System.out.println("\nงานที่ยังไม่ได้ทำ :");
        if (head == null) {
            System.out.println("  - เคลียร์หมดแล้ว!");
        } else {
            for (Node cur = head; cur != null; cur = cur.next) {
                System.out.println("  ✗ [" + cur.id + "] (ความสำคัญ: " + cur.priority + ") " + cur.title);
            }
        }
        System.out.println("========================================");
        System.out.println("ปิดระบบ TamStep");
    }

    /*** จุดเริ่มต้นการทำงานของโปรแกรม (Main Loop) ***/
    public static void main(String[] args) {
        TamStep app = new TamStep();
        Scanner sc = new Scanner(System.in);

        // ทำงานวนลูปไปเรื่อยๆ จนกว่าผู้ใช้จะเลือกเมนู 3 (ออก)
        while (true) {
            app.show();
            System.out.print("1.เพิ่ม  2.เคลียร์  3.ออก : ");

            String opt = sc.nextLine();

            if (opt.equals("1")) {
                // เมนูเพิ่มงานใหม่
                System.out.print("ชื่องาน : ");
                String title = sc.nextLine();
                System.out.print("ความสำคัญ (1-5) : ");
                int priority = 1;

                // ดักจับ Error กรณีผู้ใช้กรอกข้อความแทนตัวเลข
                try {
                    priority = Integer.parseInt(sc.nextLine());
                    if (priority < 1) priority = 1;
                    if (priority > 5) priority = 5;
                } catch (Exception e) {
                    System.out.println("ใส่ตัวเลขไม่ถูกต้อง ตั้งเป็นค่าเริ่มต้น (1)");
                }
                app.add(title, priority);

            } else if (opt.equals("2")) {
                // เมนูเคลียร์งาน
                System.out.print("ID งาน: ");
                try {
                    app.complete(Integer.parseInt(sc.nextLine()));
                } catch (Exception e) {
                    System.out.println("กรุณากรอกเฉพาะตัวเลข!");
                }
            } else if (opt.equals("3")) {
                // เมนูออกและสรุปผล
                app.showSummary();
                break;
            }
        }
        sc.close(); // ปิด Scanner ป้องกัน Memory Leak
    }
}