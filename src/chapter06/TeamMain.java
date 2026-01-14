package chapter06;

public class TeamMain {
    // 필드=멤버변수
    public String teamName;  // 팀명
    public String mName;     // 팀장
    public String mPhone;    // 팀장 전화번호
    public String sName;     // 부팀장
    public String name;      // 팀원명
    public String gender;    // 팀원 성별

    // 디폴트 생성자
    public TeamMain() {
    }

    // 생성자 Overload
    public TeamMain(String name, String gender) {
        this.name = name;
        this.gender = gender;
    }

    // Setter 메서드들
    public void setmName(String mName) {
        this.mName = mName;
    }

    public void setmPhone(String mPhone) {
        this.mPhone = mPhone;
    }

    // Getter 메서드들
    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getmName() {
        return mName;
    }

    public String getmPhone() {
        return mPhone;
    }
}