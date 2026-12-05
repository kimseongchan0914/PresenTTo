/**
 * 기록 파일에 한 줄로 저장할 수 있는 것
 *
 * [인터페이스] RecordFile은 StudyTime을 몰라도 되고, toRecord()만 있으면 저장합니다.
 *             나중에 다른 기록(예: 반별 통계)이 생겨도 이 인터페이스만 구현하면 됩니다.
 */
public interface Recordable {
    String toRecord();   // 파일에 쓸 한 줄
}
