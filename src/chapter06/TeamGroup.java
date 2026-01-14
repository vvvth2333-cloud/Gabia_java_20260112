package chapter06;

public class TeamGroup {

    private TeamMember_05[] member = new TeamMember_05[6];

    public void init() {
        member[0] = new TeamMember_05("홍길동", "남");
        member[1] = new TeamMember_05("부팀장", "여");
        member[2] = new TeamMember_05("팀원1", "남");
        member[3] = new TeamMember_05("팀원2", "여");
        member[4] = new TeamMember_05("팀원3", "남");
        member[5] = new TeamMember_05("팀원4", "여");
    }

    public void Disp() {
        for (int i = 0; i < member.length; i++) {  // ← 세미콜론 제거!
            System.out.print("성명: " + member[i].getName());
            System.out.println(" / 성별: " + member[i].getGender());  // ← 괄호 추가, println으로 변경
        }
    }
}