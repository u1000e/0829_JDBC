package com.kh;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class TeamGenerator {
    
    // 각 팀을 출력하는 스레드 클래스
    static class TeamPrinter extends Thread {
        private List<String> members;
        private int teamNumber;
        private Random random;
        
        public TeamPrinter(List<String> members, int teamNumber) {
            this.members = members;
            this.teamNumber = teamNumber;
            this.random = new Random();
        }
        
        @Override
        public void run() {
            try {
                // 각 스레드마다 랜덤한 시간 동안 대기 (다른 타이밍에 출력하기 위함)
                Thread.sleep(random.nextInt(3000));
                
                // 조 정보 출력
                System.out.println("\n===== " + teamNumber + "조 =====");
                for (String member : members) {
                    System.out.println(member);
                    // 각 이름을 출력할 때도 약간의 딜레이
                    Thread.sleep(random.nextInt(500));
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void main(String[] args) {
        // 20명의 수강생 이름 배열
        String[] students = {
                "강병준", "강현성", "김윤기", "김태호", "김하늘", 
                "박성민", "박세혁", "박수현", "박채형", "박현준", 
                "배주영", "백준걸", "선승제", "안예성", "안준영", 
                "유성현", "이승욱", "채정민", "최준영", "현금자"
        };
        
        // 랜덤하게 섞기
        List<String> studentList = new ArrayList<>(Arrays.asList(students));
        Collections.shuffle(studentList);
        
        // 2명씩 10개 조로 나누기
        List<List<String>> teams = new ArrayList<>();
        for (int i = 0; i < studentList.size(); i += 2) {
            teams.add(Arrays.asList(studentList.get(i), studentList.get(i + 1)));
        }
        
        // 각 팀에 대한 스레드 생성 및 실행
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < teams.size(); i++) {
            Thread thread = new TeamPrinter(teams.get(i), i + 1);
            threads.add(thread);
            thread.start();
        }
        
        // 모든 스레드가 종료될 때까지 대기
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("\n모든 조 편성이 완료되었습니다! (총 10개 조)");
    }
}