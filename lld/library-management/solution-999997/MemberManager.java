import java.util.*;

public class MemberManager {
    private final Map<Integer, Member> members = new HashMap<>();

    public synchronized void register(Member member) {
        if (members.putIfAbsent(member.getId(), member) != null) {
            throw new IllegalArgumentException("Member id already exists: " + member.getId());
        }
    }

    public synchronized void delete(int memberId) {
        getMember(memberId);
        members.remove(memberId);
    }

    public synchronized Member getMember(int memberId) {
        Member member = members.get(memberId);
        if (member == null) {
            throw new IllegalArgumentException("No member with id: " + memberId);
        }
        return member;
    }
}
