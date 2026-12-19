//680610848 Apiwit Autchariinsee

public class HealthRecord {
    private int height; // ความสูงของคนนี้

    // ค่าขอบเขตความสูงและค่าสำรอง
    private static final int MIN_PERMITTED_HEIGHT = 30; // ความสูงต่ำสุดที่รับได้
    private static final int MAX_PERMITTED_HEIGHT = 275; // ความสูงสูงสุดที่รับได้
    private static final int DEFAULT_HEIGHT = 165; // ค่าเริ่มต้นถ้าใส่ค่าผิดช่วง

    // ตัวแปรเก็บสถิติรวมของทั้งคลาส
    private static int tallestHeight = MIN_PERMITTED_HEIGHT; // ความสูงมากสุดที่เคยเจอ
    private static int shortestHeight = MAX_PERMITTED_HEIGHT; // ความสูงน้อยสุดที่เคยเจอ

    private static int counter = 0;
    private static double averageHeight;

    // ตั้งค่าความสูงและอัปเดตสถิติรวม
    public void setHeight(int height){

        if(height < MIN_PERMITTED_HEIGHT || height > MAX_PERMITTED_HEIGHT){
            height = DEFAULT_HEIGHT;
        }

        if(this.height == 0){ //บันทึกส่วนสูงรอบเเรก
            averageHeight = (averageHeight * counter + height) / (counter + 1); //ค่าเฉลี่ยใหม่ = (ค่าเฉลี่ยเดิม × จำนวนคนเดิม + ส่วนสูงคนใหม่) ÷ จำนวนคนใหม่
        }else{ //กรณีแก้ส่วนสูง
            averageHeight = (averageHeight * counter - this.height + height) / counter; //ค่าเฉลี่ยใหม่ = (ค่าเฉลี่ยเดิม × จำนวนคน − ส่วนสูงเก่า + ส่วนสูงใหม่) ÷ จำนวนคน
        }

        this.height = height;

        // เช็คค่าสูงสุด
        if(this.height > tallestHeight){
            tallestHeight = this.height;
        }
        // เช็กค่าต่ำสุด
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }

    }


    // รับความสูงแล้วส่งไปตรวจและเก็บผ่าน setHeight
    public HealthRecord(int height){
        this.setHeight(height);
        counter++;
    }

    // คืนค่าความสูงของออบเจกต์นี้
    public int getHeight(){
        return height;
    }

    // คืนค่าความสูงมากสุดของทั้งคลาส
    public static int getTallestHeight(){
        return tallestHeight;
    }

    // คืนค่าความสูงน้อยสุดของทั้งคลาส
    public static int getShortestHeight(){
        return shortestHeight;
    }

    // คืนข้อความรายละเอียดของคนนี้
    public String getDetails(){
        return "Height(cm): " + getHeight();
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    // คืนข้อความสรุปสถิติของทั้งคลาส
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n"
                + "The shortest height (cm): " + getShortestHeight() + "\n"
                + "The average height (cm): " + getAverageHeight();
    }

    public static void displayClassDetails(){
        System.out.println(getClassDetails());
    }
}