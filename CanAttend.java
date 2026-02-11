//Adam Walker 2/10/26

import java.util.ArrayList;

public class CanAttend {

	//precondition: 
	//postcondition: 
	public static boolean canAttend(ArrayList<MeetingInterval> meetings) {
		//your implementation here
		for(int i = 1;i < meetings.size();i++){
			if(meetings.get(i-1).getEnd() > meetings.get(i).getStart() && meetings.get(i).getStart() > meetings.get(i-1).getStart()){
				return false;
			}
		}
		return true; //replace me with actual logic please!
	}
	public static void main(String[] args) {
		ArrayList<MeetingInterval> meet = new ArrayList<MeetingInterval>();
		for(int i =0; i<10; i++) {
			int start = (int)(Math.random()*2399);
			int end = start + ((int)(Math.random()*(2399-start)));
			meet.add(new MeetingInterval(start, end));
		}
		System.out.println(canAttend(meet) ? "There is no conflict with attending "+meet+" meetings":"Can't attend "+meet+" meetings due to conflict");
		//please include additional testing here!
		ArrayList<MeetingInterval> meet2 = new ArrayList<MeetingInterval>();
		meet2.add(new MeetingInterval(160,190));
		meet2.add(new MeetingInterval(200,240));
		System.out.println(canAttend(meet2) ? "There is no conflict with attending "+meet2+" meetings":"Can't attend "+meet2+" meetings due to conflict");
	}
}

