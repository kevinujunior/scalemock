public class MemberManager {
    
    Map<Integer,Member> members;

    public MemberManager(){
        members = new HashMap<>();
    }


    public void register(Member member){
        if(!members.containsKey(member.id)){
            members.put(member.id,member);
        }
    }

    public void delete(Member member){
        if(members.containsKey(member.id)){
            members.remove(member.id);
        }
    }
}