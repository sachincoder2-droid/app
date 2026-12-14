package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 KU2[], still in use, count: 1, list:
  (r0v2 KU2[]) from 0x007d: CONSTRUCTOR (r0v2 KU2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: m70.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class KU2 {
    ABOUT_USER("about_user", "About him", "Identity, work, where he lives, his situation and circumstances. The durable facts about who this person is."),
    /* JADX INFO: Fake field, exist only in values array */
    ROUTINE("routine", "Routine", "Time-of-day and day-of-week patterns — when he wakes, works, commutes, winds down. Only what was OBSERVED in the activity log, never what he said his routine is."),
    PEOPLE("people", "People", "Who matters to him, their relationship to him, and — importantly — how HE refers to them versus the contact name on the phone."),
    PREFERENCES("preferences", "Preferences", "Likes, dislikes, style, and how he wants to be spoken to. Length of answers, tone, what annoys him."),
    PROJECTS("projects", "Projects", "What he is working on and the current state of each. Drop a project once the evidence says it is finished or abandoned."),
    DEVICES("devices", "Devices", "His phone, home, IoT and hardware setup. What is connected to what, and what he calls each thing."),
    /* JADX INFO: Fake field, exist only in values array */
    LEARNED("learned", "What I've learned", "What YOU have learned about serving him well — from what actually worked and what did not. Not facts about him: lessons about how to help him. Each line should be something you would do differently.");

    public static final C7592sE0 R = new C7592sE0();
    public static final List S = AbstractC6820pM.i("whatsapp", "call", "sms", "contact", "email", "telegram", "message", "favorite", "sos");
    public static final List T = AbstractC6820pM.i("code", "coding", "research", "script", "document", "github", "gitlab", "notion", "linear", "todoist", "whiteboard", "web_project", "mission");
    public static final List U = AbstractC6820pM.i("torch", "bluetooth", "wifi", "volume", "brightness", "smart", "home", "device", "airplane", "ringer", "screen", "alarm", "battery");
    public static final /* synthetic */ C5954m70 b0;
    public final String O;
    public final String P;
    public final String Q;

    static {
        b0 = new C5954m70(new KU2[]{r6, r1, r2, r3, r4, r5, new KU2("learned", "What I've learned", "What YOU have learned about serving him well — from what actually worked and what did not. Not facts about him: lessons about how to help him. Each line should be something you would do differently.")});
    }

    public KU2(String str, String str2, String str3) {
        super(str, i);
        this.O = str;
        this.P = str2;
        this.Q = str3;
    }

    public static KU2 valueOf(String str) {
        return (KU2) Enum.valueOf(KU2.class, str);
    }

    public static KU2[] values() {
        return (KU2[]) a0.clone();
    }

    public final String a() {
        return NK.h(new StringBuilder(), this.O, ".md");
    }

    public final boolean b(C6758p70 c6758p70) {
        String strQ = AbstractC6552oM.Q(c6758p70.f, " ", null, null, C5779lT2.b0, 30);
        int iOrdinal = ordinal();
        EnumC7293r70 enumC7293r70 = c6758p70.c;
        EnumC2167Uv1 enumC2167Uv1 = c6758p70.h;
        switch (iOrdinal) {
            case 0:
                if (enumC7293r70 != EnumC7293r70.O) {
                    return false;
                }
                break;
            case 1:
                break;
            case 2:
                List list = S;
                if ((list instanceof Collection) && list.isEmpty()) {
                    return false;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC5868ln2.x(strQ, (String) it.next(), false)) {
                        break;
                    }
                }
                return false;
            case 3:
                if ((enumC2167Uv1 == null || (enumC2167Uv1 != EnumC2167Uv1.Q && enumC2167Uv1 != EnumC2167Uv1.R && enumC2167Uv1 != EnumC2167Uv1.S && enumC2167Uv1 != EnumC2167Uv1.U)) && enumC7293r70 != EnumC7293r70.R) {
                    return false;
                }
                break;
            case 4:
                List list2 = T;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    return false;
                }
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (AbstractC5868ln2.x(strQ, (String) it2.next(), false)) {
                        break;
                    }
                }
                return false;
            case 5:
                List list3 = U;
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    return false;
                }
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    if (AbstractC5868ln2.x(strQ, (String) it3.next(), false)) {
                        break;
                    }
                }
                return false;
            case 6:
                if (enumC2167Uv1 == null) {
                    return false;
                }
                break;
            default:
                throw new C6288nN();
        }
        return true;
    }
}
