package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import android.widget.FrameLayout;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class UK2 extends FrameLayout {
    public static final /* synthetic */ int i0 = 0;
    public InterfaceC0035Ai0 O;
    public InterfaceC0035Ai0 P;
    public InterfaceC0035Ai0 Q;
    public String R;
    public boolean S;
    public final TK2 T;
    public final TK2 U;
    public TK2 V;
    public EnumC3991en W;
    public File a0;
    public boolean b0;
    public EnumC3991en c0;
    public int d0;
    public long e0;
    public final C0901Iq2 f0;
    public final Handler g0;
    public boolean h0;

    public UK2(Context context) {
        super(context);
        this.R = "home";
        TK2 tk2 = new TK2(this, new RK2(context), "A");
        this.T = tk2;
        TK2 tk3 = new TK2(this, new RK2(context), "B");
        this.U = tk3;
        this.V = tk2;
        this.f0 = new C0901Iq2();
        this.g0 = new Handler(Looper.getMainLooper());
        for (TK2 tk4 : AbstractC6820pM.i(tk2, tk3)) {
            tk4.a.setRenderer(tk4.j);
            RK2 rk2 = tk4.a;
            rk2.setAlpha(0.0f);
            addView(rk2, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public final void a() {
        final EnumC3991en enumC3991en;
        File file;
        int i;
        String str;
        if (this.h0 || this.b0 || (enumC3991en = this.W) == null || (file = this.a0) == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        TK2 tk2 = this.V;
        TK2 tk3 = this.U;
        TK2 tk4 = this.T;
        final TK2 tk5 = tk2 == tk4 ? tk3 : tk4;
        long j = this.c0 == enumC3991en ? this.e0 : 0L;
        EnumC3991en enumC3991en2 = tk2.e;
        EnumC3991en enumC3991en3 = tk5.e;
        boolean z = tk5.f;
        long j2 = tk5.g;
        boolean z2 = tk5.c != null;
        int i2 = tk5.h;
        long j3 = j;
        long j4 = tk5.i;
        boolean z3 = tk5.d != null;
        if (AbstractC2894ag3.b(enumC3991en2, enumC3991en)) {
            i = (!z || AbstractC2894ag3.b(enumC3991en3, enumC3991en)) ? 1 : 2;
        } else if (AbstractC2894ag3.b(enumC3991en3, enumC3991en) && z) {
            i = jUptimeMillis - j2 >= 4000 ? 4 : 3;
        } else if (!z3) {
            i = 5;
        } else if (z2 || z) {
            i = 6;
        } else if (i2 <= 0 || jUptimeMillis - j4 >= 1500) {
            i = jUptimeMillis < j3 ? 8 : 9;
        } else {
            i = 7;
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 1) {
            e(tk5);
            return;
        }
        String str2 = enumC3991en.O;
        String str3 = tk5.b;
        if (iC == 3) {
            long j5 = jUptimeMillis - tk5.g;
            String str4 = this.R;
            StringBuilder sbM = AbstractC0094Ax.m("AVATAR open failed clip=", str2, ": no answer at=prepare ms=", j5);
            sbM.append(" slot=");
            sbM.append(str3);
            sbM.append(" ");
            sbM.append(str4);
            AbstractC3806e6.c(sbM.toString());
            e(tk5);
            b(enumC3991en, jUptimeMillis);
            return;
        }
        if (iC == 5) {
            e(tk5);
            return;
        }
        if (iC != 8) {
            return;
        }
        if (tk5.h > 0) {
            StringBuilder sbM2 = AbstractC0094Ax.m("AVATAR slot ", str3, " not let go after ", jUptimeMillis - tk5.i);
            sbM2.append(" ms, opening ");
            sbM2.append(str2);
            sbM2.append(" anyway");
            AbstractC3806e6.c(sbM2.toString());
        }
        if (tk5.c != null) {
            e(tk5);
            return;
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        tk5.e = enumC3991en;
        tk5.f = true;
        tk5.g = jUptimeMillis;
        String str5 = "setDataSource";
        try {
            mediaPlayer.setDataSource(file.getAbsolutePath());
            mediaPlayer.setSurface(tk5.d);
            mediaPlayer.setLooping(enumC3991en.P);
            mediaPlayer.setVolume(0.0f, 0.0f);
            mediaPlayer.setOnVideoSizeChangedListener(new C9031xc1(tk5, 1));
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: PK2
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    Object nu1;
                    String str6;
                    String str7;
                    EnumC3991en enumC3991en4;
                    String str8;
                    UK2 uk2 = this;
                    if (uk2.h0) {
                        return;
                    }
                    TK2 tk6 = tk5;
                    if (tk6.c != mediaPlayer2) {
                        return;
                    }
                    tk6.f = false;
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - tk6.g;
                    try {
                        mediaPlayer2.start();
                        nu1 = UG2.a;
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (nu1 instanceof NU1) {
                        Throwable thA = OU1.a(nu1);
                        String simpleName = thA != null ? thA.getClass().getSimpleName() : null;
                        String str9 = uk2.R;
                        StringBuilder sb = new StringBuilder("AVATAR open failed clip=");
                        EnumC3991en enumC3991en5 = enumC3991en;
                        AbstractC0707Gu0.p(sb, enumC3991en5.O, ": ", simpleName, " at=start slot=");
                        sb.append(tk6.b);
                        sb.append(" ");
                        sb.append(str9);
                        AbstractC3806e6.c(sb.toString());
                        uk2.e(tk6);
                        uk2.b(enumC3991en5, SystemClock.uptimeMillis());
                        return;
                    }
                    TK2 tk7 = uk2.V;
                    uk2.V = tk6;
                    if (uk2.c0 == tk6.e) {
                        uk2.c0 = null;
                        uk2.d0 = 0;
                    }
                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                    C0901Iq2 c0901Iq2 = uk2.f0;
                    c0901Iq2.c++;
                    c0901Iq2.a(jUptimeMillis3);
                    String str10 = "-";
                    if (tk7 != tk6 && (enumC3991en4 = tk7.e) != null && (str8 = enumC3991en4.O) != null) {
                        str10 = str8;
                    }
                    EnumC3991en enumC3991en6 = tk6.e;
                    String str11 = "?";
                    if (enumC3991en6 == null || (str6 = enumC3991en6.O) == null) {
                        str6 = "?";
                    }
                    String str12 = uk2.R;
                    StringBuilder sbN = AbstractC0094Ax.n("AVATAR show ", str10, " -> ", str6, " ms=");
                    sbN.append(jUptimeMillis2);
                    sbN.append(" ");
                    sbN.append(str12);
                    AbstractC3806e6.c(sbN.toString());
                    if (!uk2.S) {
                        uk2.S = true;
                        EnumC3991en enumC3991en7 = uk2.V.e;
                        if (enumC3991en7 != null && (str7 = enumC3991en7.O) != null) {
                            str11 = str7;
                        }
                        AbstractC3806e6.c("AVATAR first clip shown ".concat(str11));
                        InterfaceC0035Ai0 interfaceC0035Ai0 = uk2.Q;
                        if (interfaceC0035Ai0 != null) {
                            interfaceC0035Ai0.a();
                        }
                    }
                    tk6.a.animate().alpha(1.0f).setDuration(220L).start();
                    if (tk7 != tk6) {
                        tk7.a.animate().alpha(0.0f).setDuration(220L).withEndAction(new RunnableC3524d3(tk7.c, tk7, uk2, 21)).start();
                    }
                }
            });
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: QK2
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    InterfaceC0035Ai0 interfaceC0035Ai0;
                    if (tk5.c != mediaPlayer2 || enumC3991en.P || (interfaceC0035Ai0 = this.O) == null) {
                        return;
                    }
                    interfaceC0035Ai0.a();
                }
            });
            mediaPlayer.setOnErrorListener(new C9299yc1(enumC3991en, tk5, this));
            tk5.c = mediaPlayer;
            str5 = "prepareAsync";
            mediaPlayer.prepareAsync();
        } catch (Throwable th) {
            file.getName();
            TK2 tk6 = tk4;
            if (tk5 == tk6) {
                tk6 = tk3;
            }
            String name = file.getName();
            String simpleName = th.getClass().getSimpleName();
            Surface surface = tk5.d;
            Object objValueOf = surface != null ? Boolean.valueOf(surface.isValid()) : "none";
            int i3 = tk5.h;
            EnumC3991en enumC3991en4 = tk6.e;
            if (enumC3991en4 == null || (str = enumC3991en4.O) == null) {
                str = "-";
            }
            String str6 = this.R;
            StringBuilder sbN = AbstractC0094Ax.n("AVATAR open failed clip=", str2, " file=", name, ": ");
            AbstractC0707Gu0.p(sbN, simpleName, " at=", str5, " slot=");
            sbN.append(str3);
            sbN.append(" surf=");
            sbN.append(objValueOf);
            sbN.append(" rel=");
            AbstractC0094Ax.s(i3, " other=", str, " ", sbN);
            AbstractC0094Ax.y(sbN, str6);
            tk5.c = null;
            tk5.e = null;
            tk5.f = false;
            c(tk5, mediaPlayer);
            if (tk5 != this.V) {
                b(enumC3991en, SystemClock.uptimeMillis());
                return;
            }
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.P;
            if (interfaceC0035Ai0 != null) {
                interfaceC0035Ai0.a();
            }
        }
    }

    public final void b(EnumC3991en enumC3991en, long j) {
        long jF;
        this.f0.d++;
        if (this.c0 == enumC3991en) {
            this.d0++;
        } else {
            this.c0 = enumC3991en;
            this.d0 = 1;
        }
        int i = this.d0;
        if (i <= 0) {
            jF = 0;
        } else {
            int i2 = i - 1;
            if (i2 > 10) {
                i2 = 10;
            }
            jF = AbstractC9316yf3.f(250 << i2, 8000L);
        }
        this.e0 = j + jF;
        boolean z = enumC3991en.P;
        int i3 = this.d0;
        if (z || i3 < 3) {
            return;
        }
        String str = this.R;
        StringBuilder sb = new StringBuilder("AVATAR gave up clip=");
        NK.i(i3, enumC3991en.O, " after ", " fails ", sb);
        AbstractC0094Ax.y(sb, str);
        this.d0 = 0;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.O;
        if (interfaceC0035Ai0 != null) {
            interfaceC0035Ai0.a();
        }
    }

    public final void c(TK2 tk2, MediaPlayer mediaPlayer) {
        if (tk2.h == 0) {
            tk2.i = SystemClock.uptimeMillis();
        }
        tk2.h++;
        AbstractC4207fb3.q("avatar-clip-release", new C0761Hh2(this, mediaPlayer, tk2, 12));
    }

    public final void d() {
        String str;
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0901Iq2 c0901Iq2 = this.f0;
        String str2 = null;
        if (c0901Iq2.b >= 0) {
            String strB = c0901Iq2.b(jUptimeMillis);
            c0901Iq2.b = -1L;
            c0901Iq2.c = 0;
            c0901Iq2.d = 0;
            c0901Iq2.e = 0L;
            c0901Iq2.f = null;
            str2 = strB;
        }
        if (str2 != null) {
            EnumC3991en enumC3991en = this.V.e;
            if (enumC3991en == null || (str = enumC3991en.O) == null) {
                str = "-";
            }
            AbstractC0094Ax.y(AbstractC0094Ax.n("AVATAR stats ", str2, " front=", str, " "), this.R);
        }
    }

    public final void e(TK2 tk2) {
        MediaPlayer mediaPlayer = tk2.c;
        tk2.c = null;
        tk2.e = null;
        tk2.f = false;
        if (mediaPlayer != null) {
            c(tk2, mediaPlayer);
        }
    }

    public final void f() {
        C2426Xi0 c2426Xi0;
        for (TK2 tk2 : AbstractC6820pM.i(this.T, this.U)) {
            MediaPlayer mediaPlayer = tk2.c;
            if (mediaPlayer != null) {
                try {
                    if (mediaPlayer.isPlaying()) {
                        mediaPlayer.pause();
                    }
                } catch (Throwable unused) {
                }
            }
            RK2 rk2 = tk2.a;
            int i = rk2.Q;
            if (i > 0) {
                rk2.Q = i - 1;
            }
            if (rk2.Q == 0 && (c2426Xi0 = rk2.P) != null) {
                synchronized (c2426Xi0.R) {
                    c2426Xi0.X = true;
                    c2426Xi0.R.notifyAll();
                }
            }
        }
    }

    public final void g() {
        Iterator it = AbstractC6820pM.i(this.T, this.U).iterator();
        while (it.hasNext()) {
            RK2 rk2 = ((TK2) it.next()).a;
            rk2.Q++;
            C2426Xi0 c2426Xi0 = rk2.P;
            if (c2426Xi0 != null) {
                synchronized (c2426Xi0.R) {
                    c2426Xi0.X = false;
                    c2426Xi0.R.notifyAll();
                }
            }
        }
        MediaPlayer mediaPlayer = this.V.c;
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    return;
                }
                mediaPlayer.start();
            } catch (Throwable unused) {
            }
        }
    }

    public final InterfaceC0035Ai0 getOnFailed() {
        return this.P;
    }

    public final InterfaceC0035Ai0 getOnFirstClipStarted() {
        return this.Q;
    }

    public final InterfaceC0035Ai0 getOnOneShotFinished() {
        return this.O;
    }

    public final String getTraceTag() {
        return this.R;
    }

    public final void h(EnumC3991en enumC3991en, File file) {
        String strB;
        String str;
        if (this.h0) {
            return;
        }
        this.b0 = false;
        this.W = enumC3991en;
        this.a0 = file;
        long jUptimeMillis = SystemClock.uptimeMillis();
        EnumC3991en enumC3991en2 = this.V.e;
        C0901Iq2 c0901Iq2 = this.f0;
        if (c0901Iq2.b < 0) {
            c0901Iq2.b = jUptimeMillis;
        }
        if (enumC3991en.equals(enumC3991en2)) {
            c0901Iq2.a(jUptimeMillis);
        } else if (!AbstractC2894ag3.b(c0901Iq2.f, enumC3991en)) {
            c0901Iq2.a(jUptimeMillis);
            c0901Iq2.f = enumC3991en;
            c0901Iq2.g = jUptimeMillis;
        }
        long j = c0901Iq2.b;
        if (j < 0 || jUptimeMillis - j < c0901Iq2.a) {
            strB = null;
        } else {
            strB = c0901Iq2.b(jUptimeMillis);
            c0901Iq2.b = jUptimeMillis;
            c0901Iq2.c = 0;
            c0901Iq2.d = 0;
            c0901Iq2.e = 0L;
            if (c0901Iq2.f != null) {
                c0901Iq2.g = jUptimeMillis;
            }
        }
        if (strB != null) {
            EnumC3991en enumC3991en3 = this.V.e;
            if (enumC3991en3 == null || (str = enumC3991en3.O) == null) {
                str = "-";
            }
            AbstractC0094Ax.y(AbstractC0094Ax.n("AVATAR stats ", strB, " front=", str, " "), this.R);
        }
        a();
    }

    public final void i() {
        if (!this.h0) {
            d();
        }
        this.h0 = true;
        this.W = null;
        this.a0 = null;
        for (TK2 tk2 : AbstractC6820pM.i(this.T, this.U)) {
            e(tk2);
            Surface surface = tk2.d;
            if (surface != null) {
                surface.release();
            }
            tk2.d = null;
            RK2 rk2 = tk2.a;
            C2426Xi0 c2426Xi0 = rk2.P;
            if (c2426Xi0 != null) {
                synchronized (c2426Xi0.R) {
                    c2426Xi0.a0 = false;
                    c2426Xi0.R.notifyAll();
                }
            }
            rk2.P = null;
        }
    }

    public final void j() {
        if (this.h0) {
            return;
        }
        this.b0 = true;
        d();
        Iterator it = AbstractC6820pM.i(this.T, this.U).iterator();
        while (it.hasNext()) {
            e((TK2) it.next());
        }
    }

    public final void setOnFailed(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.P = interfaceC0035Ai0;
    }

    public final void setOnFirstClipStarted(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.Q = interfaceC0035Ai0;
    }

    public final void setOnOneShotFinished(InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.O = interfaceC0035Ai0;
    }

    public final void setTraceTag(String str) {
        this.R = str;
    }

    public final void setVoiceLevel(float f) {
        float fH = (AbstractC9316yf3.h(f, 0.0f, 1.0f) * 0.018f) + 1.0f;
        float fH2 = AbstractC9316yf3.h(f, 0.0f, 1.0f) * (-4.0f) * getResources().getDisplayMetrics().density;
        for (TK2 tk2 : AbstractC6820pM.i(this.T, this.U)) {
            tk2.a.setScaleX(fH);
            RK2 rk2 = tk2.a;
            rk2.setScaleY(fH);
            rk2.setTranslationY(fH2);
        }
    }
}
