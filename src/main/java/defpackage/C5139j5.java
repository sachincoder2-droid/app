package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: j5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5139j5 {
    public final C4337g5 a;
    public final InterfaceC0139Bi0 b;
    public volatile String c;
    public C2345Wo d = new C2345Wo();
    public final C4535gp e = new C4535gp();
    public final C6302nQ1 f = new C6302nQ1();
    public final C6222n70[] g;
    public final ArrayList h;

    public C5139j5(C4337g5 c4337g5, C5491kO2 c5491kO2) {
        this.a = c4337g5;
        this.b = c5491kO2;
        C6222n70[] c6222n70Arr = new C6222n70[3];
        for (int i = 0; i < 3; i++) {
            c6222n70Arr[i] = new C6222n70(1000L);
        }
        this.g = c6222n70Arr;
        this.h = new ArrayList();
    }

    public static String c(float f) {
        return Float.isNaN(f) ? "-" : String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
    }

    public final void a(String str) {
        if (this.c != null) {
            return;
        }
        this.c = str;
        this.h.clear();
        try {
            this.b.k("BARGE aec3 off why=".concat(Ac3.l(str)));
        } catch (Throwable unused) {
        }
    }

    public final boolean b() {
        return this.c == null;
    }

    public final String d() {
        String strC = c(this.a.j);
        float f = this.a.j;
        if (!Float.isNaN(f)) {
            f += C4605h5.D.i;
        }
        String strC2 = c(f);
        String strC3 = c(this.a.k);
        String strC4 = c(this.a.l);
        String strC5 = c(this.a.u);
        long j = this.a.n;
        long j2 = this.a.s;
        long j3 = this.a.b.d.l;
        int i = this.a.b.n;
        String engine = this.a.a.getEngine();
        String strC6 = c(this.a.m);
        long j4 = this.a.p;
        int i2 = this.a.q;
        int i3 = this.a.r;
        int i4 = this.a.w;
        String strC7 = c(this.a.x);
        C4337g5 c4337g5 = this.a;
        C7546s40 c7546s40 = c4337g5.v;
        int i5 = c7546s40.u;
        int i6 = c7546s40.w;
        String strC8 = c(c4337g5.y);
        int i7 = this.a.h;
        StringBuilder sbN = AbstractC0094Ax.n(" aec_delay_ms=", strC, " delay_ms=", strC2, " erle_db=");
        AbstractC0707Gu0.p(sbN, strC3, " erl_db=", strC4, " room_db=");
        sbN.append(strC5);
        sbN.append(" processed=");
        sbN.append(j);
        PU1.h(sbN, " render_active=", j2, " dropped_ref=");
        sbN.append(j3);
        sbN.append(" lost_events=");
        sbN.append(i);
        AbstractC0707Gu0.p(sbN, " engine=", engine, " block_us=", strC6);
        PU1.h(sbN, " idle_frames=", j4, " restarts=");
        AbstractC0094Ax.x(sbN, i2, " concurrent=", i3, " echo_shift_ms=");
        AbstractC0094Ax.s(i4, " echo_heard_ms=", strC7, " echo_moves=", sbN);
        AbstractC0094Ax.x(sbN, i5, " echo_rebases=", i6, " echo_confirmed_ms=");
        sbN.append(strC8);
        sbN.append(" delay_in_use_ms=");
        sbN.append(i7);
        return sbN.toString();
    }
}
