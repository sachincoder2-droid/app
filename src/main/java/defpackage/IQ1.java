package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class IQ1 {
    public static final Set c = B52.i("go_to_sleep", "sos_alert", "answer_call", "reject_call", "end_call", "mute_mic");
    public static final Set d = Collections.singleton("sos_alert");
    public final long a = 60000;
    public final HashMap b = new HashMap();

    public static boolean a(HQ1 hq1, HQ1 hq2) {
        return hq1.a != hq2.a || hq1.b > hq2.b || hq1.c > hq2.c;
    }

    public final GQ1 b(long j, HQ1 hq1, String str) {
        synchronized (this.b) {
            FQ1 fq1 = (FQ1) this.b.get(str);
            if (fq1 == null) {
                return null;
            }
            if (j - fq1.c > this.a) {
                this.b.remove(str);
                return null;
            }
            if (a(hq1, fq1.b)) {
                this.b.remove(str);
                return null;
            }
            boolean z = true;
            fq1.d++;
            fq1.c = j;
            JSONObject jSONObject = new JSONObject(fq1.a);
            int i = fq1.d;
            if (i != 2) {
                z = false;
            }
            return new GQ1(i, jSONObject, z);
        }
    }

    public final boolean c(String str, HQ1 hq1) {
        synchronized (this.b) {
            FQ1 fq1 = (FQ1) this.b.get(str);
            if (fq1 == null) {
                return true;
            }
            return a(hq1, fq1.b);
        }
    }
}
