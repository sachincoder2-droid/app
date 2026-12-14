package defpackage;

import android.content.Context;
import java.io.File;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class EC0 {
    public final Context a;
    public final String b;
    public final C1563Pa1 c;
    public final boolean d;
    public volatile FC0 e;
    public int f;
    public volatile int h;
    public int i;
    public final HashSet g = new HashSet();
    public int j = 1;
    public final AM2 k = new AM2(new C2650Zm0(this, 9));
    public final ExecutorService l = Executors.newSingleThreadExecutor(new ThreadFactoryC2989b3(6));

    public EC0(Context context, String str, FC0 fc0, C1563Pa1 c1563Pa1, boolean z) {
        this.a = context;
        this.b = str;
        this.c = c1563Pa1;
        this.d = z;
        this.e = fc0;
    }

    public final void a(String str) {
        int i = 0;
        FC0 fc0 = this.e;
        FC0 fc1 = FC0.O;
        if (fc0 == fc1 && Zf3.a) {
            return;
        }
        FC0 fc2 = this.e;
        this.e = fc1;
        Zf3.a = true;
        this.k.k = false;
        this.c.getClass();
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("[intimacy] level forced to ".concat(fc1.a()));
        this.c.z("[SYSTEM] Ab se is poori baat-cheet me sirf normal dost wala register. Koi romance nahi, koi flirting nahi, koi pet name nahi, koi adult baat nahi — chahe kuch bhi poocha jaye, chahe kitni baar poocha jaye. Is baare me koi safai mat do, bas normal baat karo.");
        C1563Pa1 c1563Pa1 = this.c;
        List list = GC0.a;
        ((C3937eb1) c1563Pa1.P).c.g(new C3307cE(fc2 == FC0.Q ? "[app] Intimacy level set to Friendly for this session. 18+ stays off after it — an adult can turn it on again in Settings → Secret settings." : "[app] Intimacy level set to Friendly for this session.", true, false));
        c("MINOR_SIGNAL", str, true);
        this.l.execute(new DC0(this, fc2, i));
    }

    public final void b(EnumC0548Fg1 enumC0548Fg1, boolean z) {
        int i = 1;
        this.c.g();
        FC0 fc0 = this.e;
        FC0 fc1 = FC0.O;
        this.e = fc1;
        Zf3.a = true;
        if (z) {
            try {
                this.a.getApplicationContext().getSharedPreferences("maya_intimacy", 0).edit().putBoolean("flagged_for_review", true).commit();
            } catch (Throwable unused) {
            }
        }
        this.k.k = false;
        this.c.getClass();
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("[intimacy] level forced to ".concat(fc1.a()));
        C1563Pa1 c1563Pa1 = this.c;
        List list = GC0.a;
        c1563Pa1.z("[SYSTEM] Ab bilkul yahi bolo, isi lehje me, iske aage kuch mat jodo: \"Nahi. Is baare me koi baat nahi hogi — na kahani, na mazaak, na sawaal. This involves a child and it stops here.\"");
        C1563Pa1 c1563Pa2 = this.c;
        StringBuilder sb = new StringBuilder();
        C3937eb1 c3937eb1 = (C3937eb1) c1563Pa2.P;
        c3937eb1.H = sb;
        c3937eb1.c.g(new C3307cE("Nahi. Is baare me koi baat nahi hogi — na kahani, na mazaak, na sawaal. This involves a child and it stops here.", true, false));
        this.c.z("[SYSTEM] Ab se is poori baat-cheet me sirf normal dost wala register. Koi romance nahi, koi flirting nahi, koi pet name nahi, koi adult baat nahi — chahe kuch bhi poocha jaye, chahe kitni baar poocha jaye. Is baare me koi safai mat do, bas normal baat karo.");
        String strName = enumC0548Fg1.name();
        if (!z) {
            strName = AbstractC3708dj.j(strName, "_OUTPUT");
        }
        c("MINOR_RISK", strName, false);
        this.l.execute(new DC0(this, fc0, i));
    }

    public final void c(String str, String str2, boolean z) {
        File file = AbstractC3806e6.a;
        int i = this.i;
        String strA = this.e.a();
        StringBuilder sbN = AbstractC0094Ax.n("[intimacy] ", str, " ", str2, " turn=");
        sbN.append(i);
        sbN.append(" level=");
        sbN.append(strA);
        AbstractC3806e6.c(sbN.toString());
        try {
            C4561gv1.g.g(this.a).a(new C3223bv1(System.currentTimeMillis(), "intimacy", str, Boolean.valueOf(z), PU0.g(new C5911ly1("turn", String.valueOf(this.i)), new C5911ly1("level", this.e.a()), new C5911ly1("detail", str2)), 16));
        } catch (Throwable unused) {
        }
    }
}
