package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: he1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4756he1 {
    public static final List a;
    public static final LQ1 b;
    public static final LQ1 c;
    public static final LQ1 d;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        a = AbstractC6820pM.i(new LQ1("\\b(password|passwd|paasword|paswrd|pass\\s?code|pin|mpin|upi\\s?pin|otp|cvv|cvc|passphrase|secret\\s?key|api\\s?key|access\\s?token|auth\\s?token|private\\s?key|seed\\s?phrase)\\b", mq1), new LQ1("\\b(?:\\d[ -]?){12,19}\\b"), new LQ1("\\b\\d{4}[ -]\\d{4}[ -]\\d{4}\\b"), new LQ1("\\b(sk-[A-Za-z0-9_-]{16,}|AIza[A-Za-z0-9_-]{20,}|ghp_[A-Za-z0-9]{20,})"));
        b = new LQ1("\\b(aaj|abhi|today|right now|is waqt|filhal|currently)\\b.{0,40}\\b(tired|thak|thaka|bore|bored|hungry|bhookh|sad|udaas|happy|khush|busy|free|sick|bimar|raining|baarish|garmi|thand|mood)\\b", mq1);
        c = new LQ1("^\\s*(mausam|weather|temperature|traffic)\\b", mq1);
        d = new LQ1("^\\s*(open|kholo|khol|close|band|play|chalao|call|karo|kar|send|bhejo|set|lagao|search|dhundo|turn|start|stop|delete|remind)\\b", mq1);
    }

    public static boolean a(String str) {
        List list = a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((LQ1) it.next()).a(str)) {
                return true;
            }
        }
        return false;
    }
}
