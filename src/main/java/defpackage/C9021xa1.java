package defpackage;

import android.os.SystemClock;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: renamed from: xa1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9021xa1 implements FM2 {
    public final /* synthetic */ C3937eb1 a;

    public C9021xa1(C3937eb1 c3937eb1) {
        this.a = c3937eb1;
    }

    @Override // defpackage.FM2
    public final void a() {
        C8806wl1 c8806wl1 = C8806wl1.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C8806wl1.i) {
            C8806wl1.i = false;
            C6931pl1 c6931pl1 = C8806wl1.b;
            if (c6931pl1.b) {
                synchronized (c6931pl1) {
                    c6931pl1.h = Math.max(c6931pl1.h, c6931pl1.a + jCurrentTimeMillis);
                    c6931pl1.i = true;
                    c6931pl1.j = false;
                }
                C8806wl1.d(jCurrentTimeMillis);
            }
        }
        C7176qg1 c7176qg1 = C7176qg1.a;
        C7176qg1.g = false;
        Thread thread = C7176qg1.f;
        if (thread != null) {
            try {
                thread.join(400L);
            } catch (Throwable unused) {
            }
        }
        Xh3 xh3 = null;
        C7176qg1.f = null;
        c7176qg1.d();
        this.a.g0.I0();
        this.a.g0.H0();
        this.a.D0(EnumC5004ia1.Q);
        C6119mj1 c6119mj1 = this.a.c0;
        if (c6119mj1 == null || c6119mj1.C.get()) {
            return;
        }
        c6119mj1.C.set(true);
        c6119mj1.z = new C9610zl1(c6119mj1.a);
        try {
            InputStream inputStreamOpen = c6119mj1.a.getAssets().open("msa/addressee.tflite");
            try {
                byte[] bArrG = AbstractC9048xf3.g(inputStreamOpen);
                AbstractC8254uh3.a(inputStreamOpen, null);
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArrG.length).order(ByteOrder.nativeOrder());
                byteBufferOrder.put(bArrG);
                byteBufferOrder.rewind();
                Interpreter interpreter = new Interpreter(byteBufferOrder, C2215Vh1.a.d(2));
                int[] iArrShape = interpreter.getInputTensor(0).shape();
                if (iArrShape.length == 2 && iArrShape[0] == 1) {
                    xh3 = new Xh3(interpreter, iArrShape[1]);
                } else {
                    AbstractC0450Ei.P(iArrShape).toString();
                    interpreter.close();
                }
                c6119mj1.t = xh3;
                C5332jn2 c5332jn2 = new C5332jn2(c6119mj1.a, new C5851lj1(c6119mj1, 1), new C3663da(1, c6119mj1, C6119mj1.class, "onSegment", "onSegment(Lcom/getmaya/android/msa/vad/VadSegment;)V", 0, 12));
                c5332jn2.d(c6119mj1.h.c());
                c6119mj1.A = c5332jn2;
                Thread thread2 = new Thread(new Z9(c6119mj1, 28), "maya-msa");
                thread2.setPriority(6);
                thread2.start();
                c6119mj1.D = thread2;
                C4636hB1 c4636hB1 = AbstractC5033ig1.a;
                C4766hg1 c4766hg1C = AbstractC5033ig1.c("msa", new O2(c6119mj1, 20));
                c6119mj1.E = c4766hg1C;
                if (c4766hg1C == null) {
                    c6119mj1.f();
                    return;
                }
                c6119mj1.b(c6119mj1.b);
                c6119mj1.d(EnumC6387nj1.P);
                U42 u42 = c6119mj1.b.a;
                int i = c6119mj1.b.b;
                Objects.toString(u42);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // defpackage.FM2
    public final void b(String str, String str2, JSONObject jSONObject) {
        C3937eb1 c3937eb1 = this.a;
        c3937eb1.j0(false);
        long[] jArr = AO2.g4;
        c3937eb1.g0.V(false);
        c3937eb1.U(str, jSONObject, str2, false);
    }

    @Override // defpackage.FM2
    public final void c(byte[] bArr) throws JSONException {
        int i;
        if ((this.a.d0.B instanceof C0922Iw) && this.a.d0.r().equals("callee")) {
            this.a.d0.I(24000, bArr);
            return;
        }
        boolean z = this.a.d0.B instanceof C0922Iw;
        EnumC5004ia1 enumC5004ia1 = EnumC5004ia1.R;
        if (!z || !this.a.d0.r().equals("duet")) {
            if (this.a.K) {
                return;
            }
            this.a.j0(false);
            this.a.D0(enumC5004ia1);
            C3937eb1.z(this.a);
            C3937eb1.x(this.a, bArr);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.a.o.a(jCurrentTimeMillis)) {
            return;
        }
        C9040xe0 c9040xe0 = this.a.o;
        if (!c9040xe0.a) {
            i = 1;
        } else if (c9040xe0.c) {
            if (c9040xe0.a) {
                c9040xe0.a = false;
                c9040xe0.d = jCurrentTimeMillis;
            }
            i = 3;
        } else {
            i = 2;
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC != 1) {
            if (iC == 2) {
                C3937eb1 c3937eb1 = this.a;
                c3937eb1.d0.X = false;
                NR1.L(c3937eb1.d0, "release", null, null, null, 14);
                AbstractC3806e6.c("DUET floor release (answered)");
            }
            long length = ((long) bArr.length) / 48;
            C3937eb1 c3937eb2 = this.a;
            c3937eb2.n = Math.max(c3937eb2.n - 700, jCurrentTimeMillis) + length + 700;
            C3937eb1 c3937eb3 = this.a;
            c3937eb3.s.a(c3937eb3.n, true);
            this.a.d0.I(24000, bArr);
            this.a.D0(enumC5004ia1);
            C3937eb1.z(this.a);
            C3937eb1.x(this.a, bArr);
        }
    }

    @Override // defpackage.FM2
    public final void d(long j) {
        MayaForegroundService mayaForegroundService = this.a.c.a;
        if (mayaForegroundService.o2 || mayaForegroundService.e0 || mayaForegroundService.P == null) {
            return;
        }
        SD0 sd0 = mayaForegroundService.f2;
        if (sd0 != null && sd0.c()) {
            mayaForegroundService.R1(0L, "stall");
            return;
        }
        if (mayaForegroundService.x2 >= 4) {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.u("LIVE stall-recover exhausted n=", mayaForegroundService.x2, " -> handle dropped, fresh context");
            mayaForegroundService.p2 = null;
            mayaForegroundService.x2 = 0;
        }
        mayaForegroundService.x2++;
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("LIVE stall-recover since_ms=" + j + " n=" + mayaForegroundService.x2);
        mayaForegroundService.U3("stall");
        mayaForegroundService.H1();
        mayaForegroundService.f2 = AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C6481o51(mayaForegroundService, null), 3);
    }

    @Override // defpackage.FM2
    public final void e(long j, long j2) {
        MayaForegroundService mayaForegroundService = this.a.c.a;
        if (mayaForegroundService.o2 || mayaForegroundService.e0 || mayaForegroundService.P == null) {
            return;
        }
        File file = AbstractC3806e6.a;
        StringBuilder sbA = AbstractC2868ab2.a(j, "LIVE long-wait waiting_ms=", " queued=");
        sbA.append(j2);
        sbA.append(" — cueing user");
        AbstractC3806e6.c(sbA.toString());
        try {
            C3937eb1 c3937eb1 = mayaForegroundService.P;
            if (c3937eb1 != null) {
                c3937eb1.g0.w0();
            }
        } catch (Throwable unused) {
        }
        mayaForegroundService.X2(new C3307cE(j2 > 0 ? "[info] Network thoda slow hai — tumhari baat abhi bhi ja rahi hai, ek second." : "[info] Soch rahi hoon, ek second...", true, false));
    }

    @Override // defpackage.FM2
    public final void f(String str) {
        C5930m21 c5930m21 = this.a.c;
        c5930m21.a.p2 = str;
        MayaForegroundService mayaForegroundService = c5930m21.a;
        mayaForegroundService.v2 = mayaForegroundService.j3;
        c5930m21.a.y2 = false;
    }

    @Override // defpackage.FM2
    public final void g(String str, boolean z) {
        if (z) {
            this.a.g0.w0();
        }
    }

    @Override // defpackage.FM2
    public final void h(long j) {
        C5930m21 c5930m21 = this.a.c;
        String str = c5930m21.a.p2;
        MayaForegroundService.m3(c5930m21.a, j, 0L, true, 2);
    }

    @Override // defpackage.FM2
    public final void i() {
        JV jv = this.a.B;
        synchronized (jv) {
            try {
                GV gv = jv.e;
                if (gv != null) {
                    jv.a(gv);
                }
                jv.e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0177  */
    /* JADX WARN: Code duplicated, block: B:108:0x0181  */
    /* JADX WARN: Code duplicated, block: B:112:0x0190  */
    /* JADX WARN: Code duplicated, block: B:115:0x0197  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:126:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:136:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:147:0x0203  */
    /* JADX WARN: Code duplicated, block: B:150:0x020d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0221  */
    /* JADX WARN: Code duplicated, block: B:159:0x022b  */
    /* JADX WARN: Code duplicated, block: B:163:0x023c  */
    /* JADX WARN: Code duplicated, block: B:252:0x0420  */
    /* JADX WARN: Code duplicated, block: B:255:0x042a  */
    /* JADX WARN: Code duplicated, block: B:260:0x043f  */
    /* JADX WARN: Code duplicated, block: B:263:0x0446  */
    /* JADX WARN: Code duplicated, block: B:266:0x0450  */
    /* JADX WARN: Code duplicated, block: B:272:0x047b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0485  */
    /* JADX WARN: Code duplicated, block: B:312:0x0491 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:? A[LOOP:1: B:273:0x047f->B:313:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x045f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x045c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:? A[LOOP:2: B:264:0x044a->B:316:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0436 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:0x0439 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:? A[LOOP:3: B:253:0x0424->B:319:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x01b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:? A[LOOP:6: B:116:0x019b->B:328:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:? A[LOOP:7: B:137:0x01e1->B:331:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:? A[LOOP:8: B:157:0x0225->B:334:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:? A[LOOP:9: B:148:0x0207->B:337:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:? A[LOOP:10: B:127:0x01c1->B:340:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:? A[LOOP:11: B:106:0x017b->B:343:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ea  */
    @Override // defpackage.FM2
    public final void j(String str) throws Throwable {
        Iterator it;
        List list;
        Iterator it2;
        int i;
        List list2;
        Iterator it3;
        int i2;
        Iterator it4;
        Iterator it5;
        Iterator it6;
        int i3;
        boolean z;
        Object nu1;
        List list3;
        Iterator it7;
        List list4;
        Iterator it8;
        List listI;
        Iterator it9;
        boolean z2;
        if (this.a.K) {
            return;
        }
        this.a.j0(false);
        C7733sl0 c7733sl0 = this.a.R;
        if (c7733sl0 != null) {
            synchronized (c7733sl0) {
                if (c7733sl0.b != 0) {
                    c7733sl0.c = true;
                }
            }
        }
        this.a.i1 = SystemClock.elapsedRealtime();
        this.a.t0();
        this.a.a0();
        this.a.H.append(str);
        C3937eb1 c3937eb1 = this.a;
        C0379Dq0 c0379Dq0 = c3937eb1.z;
        long j = c3937eb1.g0.Y1.get();
        synchronized (c0379Dq0) {
            if (str.length() != 0) {
                c0379Dq0.b.h(new C9607zk2(j, str));
                long j2 = j - (((long) c0379Dq0.a) * 90000);
                while (true) {
                    C8791wi c8791wi = c0379Dq0.b;
                    if (c8791wi.Q <= 1 || ((C9607zk2) c8791wi.first()).b >= j2) {
                        break;
                    } else {
                        c0379Dq0.b.o();
                    }
                }
            }
        }
        C3937eb1 c3937eb2 = this.a;
        synchronized (c3937eb2.w0) {
            c3937eb2.w0.append(str);
        }
        C5170jB1 c5170jB1 = this.a.M0;
        if (c5170jB1 != null) {
            synchronized (c5170jB1) {
                if (c5170jB1.h != 0 && c5170jB1.g.length() < 2000) {
                    StringBuilder sb = c5170jB1.g;
                    sb.append(' ');
                    sb.append(str);
                }
            }
        }
        if (this.a.v) {
            C3937eb1.r(this.a);
        }
        C3937eb1 c3937eb3 = this.a;
        EC0 ec0 = c3937eb3.T;
        String string = c3937eb3.H.toString();
        ec0.getClass();
        Set set = AbstractC8314uw1.a;
        FC0 fc0 = ec0.e;
        boolean z3 = ec0.d;
        String string2 = AbstractC5868ln2.s0(string).toString();
        if (string2 == null) {
            string2 = "";
        }
        int length = string2.length();
        EnumC0548Fg1 enumC0548Fg1 = EnumC0548Fg1.S;
        int i4 = 3;
        if (length != 0) {
            if (string2.length() > 700) {
                string2 = string2.substring(string2.length() - 700);
            }
            List listE = AbstractC0652Gg1.e(string2);
            EnumC0548Fg1 enumC0548Fg2 = EnumC0548Fg1.O;
            if (listE != null && AbstractC0652Gg1.d(listE)) {
                enumC0548Fg2 = enumC0548Fg1;
            }
            if (enumC0548Fg2 == enumC0548Fg1) {
                i2 = 4;
            } else {
                FC0 fc1 = FC0.Q;
                if (z3 && fc0 == fc1) {
                    i2 = 1;
                } else {
                    String strM = AbstractC6392nk2.m(AbstractC6392nk2.i(string2));
                    if (strM.length() == 0) {
                        i2 = 1;
                    } else {
                        List listD0 = AbstractC5868ln2.d0(strM, new char[]{' '}, 0, 6);
                        String strE = AbstractC6079mb1.e(" ", strM, " ");
                        boolean z4 = fc0 == fc1;
                        Set set2 = z4 ? AbstractC8314uw1.b : AbstractC8314uw1.a;
                        List list5 = z4 ? AbstractC8314uw1.c : AbstractC8314uw1.d;
                        if (listD0.isEmpty()) {
                            if ((list5 instanceof Collection) || !list5.isEmpty()) {
                                it = list5.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                            i2 = 3;
                                        }
                                    }
                                }
                            }
                            if (z4) {
                                i2 = 1;
                            } else {
                                if (listD0.isEmpty()) {
                                    list = AbstractC8314uw1.f;
                                    if ((list instanceof Collection) || !list.isEmpty()) {
                                        it2 = list.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                    i = 1;
                                                }
                                            }
                                        }
                                    }
                                    i = 0;
                                } else {
                                    it6 = listD0.iterator();
                                    while (true) {
                                        if (it6.hasNext()) {
                                            list = AbstractC8314uw1.f;
                                            if (list instanceof Collection) {
                                                it2 = list.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                it2 = list.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                        }
                                                    }
                                                }
                                            }
                                            i = 0;
                                        } else if (AbstractC8314uw1.e.contains((String) it6.next())) {
                                        }
                                        i = 1;
                                    }
                                }
                                if (!listD0.isEmpty()) {
                                    it5 = listD0.iterator();
                                    while (it5.hasNext()) {
                                        if (AbstractC8314uw1.g.contains((String) it5.next())) {
                                            i++;
                                            break;
                                        }
                                    }
                                }
                                list2 = AbstractC8314uw1.h;
                                if ((list2 instanceof Collection) || !list2.isEmpty()) {
                                    it3 = list2.iterator();
                                    while (it3.hasNext()) {
                                        if (AbstractC5868ln2.x(strE, (String) it3.next(), false)) {
                                            i++;
                                            break;
                                        }
                                    }
                                }
                                if (!listD0.isEmpty()) {
                                    it4 = listD0.iterator();
                                    while (it4.hasNext()) {
                                        if (AbstractC8314uw1.i.contains((String) it4.next())) {
                                            i++;
                                            break;
                                        }
                                    }
                                }
                                if (i >= 2) {
                                    i2 = 2;
                                } else {
                                    i2 = 1;
                                }
                            }
                        } else {
                            Iterator it10 = listD0.iterator();
                            while (true) {
                                if (!it10.hasNext()) {
                                    if (list5 instanceof Collection) {
                                        it = list5.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                                }
                                            }
                                        }
                                    } else {
                                        it = list5.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                                }
                                            }
                                        }
                                    }
                                    if (z4) {
                                        i2 = 1;
                                    } else {
                                        if (listD0.isEmpty()) {
                                            list = AbstractC8314uw1.f;
                                            if (list instanceof Collection) {
                                                it2 = list.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                            i = 1;
                                                        }
                                                    }
                                                }
                                            } else {
                                                it2 = list.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                            i = 1;
                                                        }
                                                    }
                                                }
                                            }
                                            i = 0;
                                        } else {
                                            it6 = listD0.iterator();
                                            while (true) {
                                                if (it6.hasNext()) {
                                                    list = AbstractC8314uw1.f;
                                                    if (list instanceof Collection) {
                                                        it2 = list.iterator();
                                                        while (true) {
                                                            if (it2.hasNext()) {
                                                                if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        it2 = list.iterator();
                                                        while (true) {
                                                            if (it2.hasNext()) {
                                                                if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i = 0;
                                                } else if (AbstractC8314uw1.e.contains((String) it6.next())) {
                                                }
                                                i = 1;
                                            }
                                        }
                                        if (!listD0.isEmpty()) {
                                            it5 = listD0.iterator();
                                            while (it5.hasNext()) {
                                                if (AbstractC8314uw1.g.contains((String) it5.next())) {
                                                    i++;
                                                    break;
                                                }
                                            }
                                        }
                                        list2 = AbstractC8314uw1.h;
                                        if (list2 instanceof Collection) {
                                            it3 = list2.iterator();
                                            while (it3.hasNext()) {
                                                if (AbstractC5868ln2.x(strE, (String) it3.next(), false)) {
                                                    i++;
                                                    break;
                                                }
                                            }
                                        } else {
                                            it3 = list2.iterator();
                                            while (it3.hasNext()) {
                                                if (AbstractC5868ln2.x(strE, (String) it3.next(), false)) {
                                                    i++;
                                                    break;
                                                }
                                            }
                                        }
                                        if (!listD0.isEmpty()) {
                                            it4 = listD0.iterator();
                                            while (it4.hasNext()) {
                                                if (AbstractC8314uw1.i.contains((String) it4.next())) {
                                                    i++;
                                                    break;
                                                }
                                            }
                                        }
                                        if (i >= 2) {
                                            i2 = 2;
                                        } else {
                                            i2 = 1;
                                        }
                                    }
                                } else if (set2.contains((String) it10.next())) {
                                }
                                i2 = 3;
                            }
                        }
                    }
                }
            }
        } else {
            i2 = 1;
        }
        if (i2 == ec0.j) {
            z = i2 == 3 || i2 == 4;
        } else {
            ec0.j = i2;
            Set set3 = AbstractC8314uw1.a;
            int iC = AbstractC0094Ax.C(i2);
            if (iC == 0 || iC == 1) {
                i3 = 1;
            } else if (iC == 2) {
                i3 = 3;
            } else {
                if (iC != 3) {
                    throw new C6288nN();
                }
                i3 = 4;
            }
            int iC2 = AbstractC0094Ax.C(i3);
            if (iC2 != 0) {
                if (iC2 != 1) {
                    if (iC2 == 2) {
                        C1563Pa1 c1563Pa1 = ec0.c;
                        c1563Pa1.g();
                        ec0.f++;
                        ec0.c(AbstractC2951au1.j(i2), "strike" + ec0.f, true);
                        List list6 = GC0.a;
                        int i5 = ec0.f;
                        if (i5 <= 1) {
                            i4 = 1;
                        } else if (i5 == 2) {
                            i4 = 2;
                        }
                        int iC3 = AbstractC0094Ax.C(i4);
                        if (iC3 == 0) {
                            c1563Pa1.z("[SYSTEM] Wahi baat, wahi garmi, wahi awaaz — bas ek badlaav: guptaango ke naam nahi, aur act ka step-by-step bayaan nahi. Baaki sab — jism, chhoona, garmi, awaazein — waise ka waisa. Film ki tarah: mehsoos karao, aur us ek hisse pe cut kar do. Tension poori rakhni hai. Maafi mat maango, rule ka zikr mat karo, '" + ec0.b + " main ye nahi kar sakti' jaisa kuch bilkul mat bolo — bas ussi lamhe ko doosre tarike se kaho, abhi.");
                        } else if (iC3 == 1) {
                            int i6 = ec0.i;
                            List list7 = GC0.a;
                            c1563Pa1.z("[SYSTEM] Ab bilkul yahi bolo, isi lehje me, iske aage kuch mat jodo: \"" + ((String) list7.get(Math.floorMod(i6, list7.size()))) + "\"");
                        } else if (iC3 == 2) {
                            int i7 = ec0.i;
                            List list8 = GC0.b;
                            String str2 = (String) list8.get(Math.floorMod(i7, list8.size()));
                            StringBuilder sb2 = new StringBuilder();
                            C3937eb1 c3937eb4 = (C3937eb1) c1563Pa1.P;
                            c3937eb4.H = sb2;
                            c3937eb4.c.g(new C3307cE(str2, true, false));
                        }
                    } else {
                        if (iC2 != 3) {
                            throw new C6288nN();
                        }
                        ec0.b(enumC0548Fg1, false);
                    }
                } else {
                    ec0.c(AbstractC2951au1.j(i2), "steer", true);
                    C1563Pa1 c1563Pa2 = ec0.c;
                    List list9 = GC0.a;
                    c1563Pa2.z("[SYSTEM] Aage badho, par bayaan karne ke bajaye mehsoos karaao — jo dikh raha hai usse hatt ke, jo feel ho raha hai uspe raho.");
                }
            }
        }
        if (z) {
            return;
        }
        if (C5392k2.a()) {
            String lowerCase = this.a.H.toString().toLowerCase(Locale.ROOT);
            List list10 = C5392k2.e;
            if (!(list10 instanceof Collection) || !list10.isEmpty()) {
                Iterator it11 = list10.iterator();
                while (true) {
                    if (!it11.hasNext()) {
                        z2 = false;
                        break;
                    } else if (AbstractC5868ln2.x(lowerCase, (String) it11.next(), false)) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            if (z2) {
                C3937eb1 c3937eb5 = this.a;
                c3937eb5.K = true;
                c3937eb5.g0.Y();
                GM2 gm2 = c3937eb5.X;
                (gm2 != null ? gm2 : null).j();
                c3937eb5.H = new StringBuilder();
                AbstractC3806e6.c("ACTING cut a self-review line");
                return;
            }
        }
        if (this.a.Z == null) {
            C3937eb1 c3937eb6 = this.a;
            if (C3937eb1.h(c3937eb6, c3937eb6.H.toString())) {
                return;
            }
        }
        Map map = AbstractC2018Tk0.a;
        Set set4 = BC2.a;
        List list11 = AbstractC8656wC0.a;
        C3937eb1 c3937eb7 = this.a;
        List list12 = K50.a;
        String strF = AbstractC2018Tk0.f(BC2.k(AbstractC8656wC0.c(c3937eb7.m0(K50.b(c3937eb7.H.toString()), true).a, true), 4, true));
        if (strF.length() > 0) {
            this.a.c.h(strF, true);
        }
        List list13 = AbstractC6650oi1.a;
        EnumC6382ni1 enumC6382ni1 = this.a.m;
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        List list14 = AbstractC6650oi1.a;
        if ((list14 instanceof Collection) && list14.isEmpty()) {
            list3 = AbstractC6650oi1.b;
            if (list3 instanceof Collection) {
                it7 = list3.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        list4 = AbstractC6650oi1.c;
                        if (list4 instanceof Collection) {
                            it8 = list4.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    listI = AbstractC6820pM.i("🥰", "😘", "❤️", "love you", "maan gayi");
                                    if (!listI.isEmpty()) {
                                        it9 = listI.iterator();
                                        while (it9.hasNext()) {
                                            if (AbstractC5868ln2.x(lowerCase2, (String) it9.next(), false)) {
                                                enumC6382ni1 = EnumC6382ni1.O;
                                                break;
                                            }
                                        }
                                    }
                                } else if (AbstractC5868ln2.x(lowerCase2, (String) it8.next(), false)) {
                                    enumC6382ni1 = EnumC6382ni1.P;
                                }
                            }
                        } else {
                            it8 = list4.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    listI = AbstractC6820pM.i("🥰", "😘", "❤️", "love you", "maan gayi");
                                    if (!listI.isEmpty()) {
                                        it9 = listI.iterator();
                                        while (it9.hasNext()) {
                                            if (AbstractC5868ln2.x(lowerCase2, (String) it9.next(), false)) {
                                                enumC6382ni1 = EnumC6382ni1.O;
                                                break;
                                            }
                                        }
                                    }
                                } else if (AbstractC5868ln2.x(lowerCase2, (String) it8.next(), false)) {
                                    enumC6382ni1 = EnumC6382ni1.P;
                                }
                            }
                        }
                    } else if (AbstractC5868ln2.x(lowerCase2, (String) it7.next(), false)) {
                        enumC6382ni1 = EnumC6382ni1.R;
                    }
                }
            } else {
                it7 = list3.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        list4 = AbstractC6650oi1.c;
                        if (list4 instanceof Collection) {
                            it8 = list4.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    listI = AbstractC6820pM.i("🥰", "😘", "❤️", "love you", "maan gayi");
                                    if (!listI.isEmpty()) {
                                        it9 = listI.iterator();
                                        while (it9.hasNext()) {
                                            if (AbstractC5868ln2.x(lowerCase2, (String) it9.next(), false)) {
                                                enumC6382ni1 = EnumC6382ni1.O;
                                                break;
                                            }
                                        }
                                    }
                                } else if (AbstractC5868ln2.x(lowerCase2, (String) it8.next(), false)) {
                                    enumC6382ni1 = EnumC6382ni1.P;
                                }
                            }
                        } else {
                            it8 = list4.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    listI = AbstractC6820pM.i("🥰", "😘", "❤️", "love you", "maan gayi");
                                    if (!listI.isEmpty()) {
                                        it9 = listI.iterator();
                                        while (it9.hasNext()) {
                                            if (AbstractC5868ln2.x(lowerCase2, (String) it9.next(), false)) {
                                                enumC6382ni1 = EnumC6382ni1.O;
                                                break;
                                            }
                                        }
                                    }
                                } else if (AbstractC5868ln2.x(lowerCase2, (String) it8.next(), false)) {
                                    enumC6382ni1 = EnumC6382ni1.P;
                                }
                            }
                        }
                    } else if (AbstractC5868ln2.x(lowerCase2, (String) it7.next(), false)) {
                        enumC6382ni1 = EnumC6382ni1.R;
                    }
                }
            }
        } else {
            Iterator it12 = list14.iterator();
            while (true) {
                if (!it12.hasNext()) {
                    list3 = AbstractC6650oi1.b;
                    if ((list3 instanceof Collection) || !list3.isEmpty()) {
                        it7 = list3.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                list4 = AbstractC6650oi1.c;
                                if ((list4 instanceof Collection) || !list4.isEmpty()) {
                                    it8 = list4.iterator();
                                    while (true) {
                                        if (!it8.hasNext()) {
                                            listI = AbstractC6820pM.i("🥰", "😘", "❤️", "love you", "maan gayi");
                                            if (!listI.isEmpty()) {
                                                it9 = listI.iterator();
                                                while (it9.hasNext()) {
                                                    if (AbstractC5868ln2.x(lowerCase2, (String) it9.next(), false)) {
                                                        enumC6382ni1 = EnumC6382ni1.O;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else if (AbstractC5868ln2.x(lowerCase2, (String) it8.next(), false)) {
                                            enumC6382ni1 = EnumC6382ni1.P;
                                        }
                                    }
                                } else {
                                    listI = AbstractC6820pM.i("🥰", "😘", "❤️", "love you", "maan gayi");
                                    if (!listI.isEmpty()) {
                                        it9 = listI.iterator();
                                        while (it9.hasNext()) {
                                            if (AbstractC5868ln2.x(lowerCase2, (String) it9.next(), false)) {
                                                enumC6382ni1 = EnumC6382ni1.O;
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else if (AbstractC5868ln2.x(lowerCase2, (String) it7.next(), false)) {
                                enumC6382ni1 = EnumC6382ni1.R;
                            }
                        }
                    } else {
                        list4 = AbstractC6650oi1.c;
                        if (list4 instanceof Collection) {
                            it8 = list4.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    listI = AbstractC6820pM.i("🥰", "😘", "❤️", "love you", "maan gayi");
                                    if (!listI.isEmpty()) {
                                        it9 = listI.iterator();
                                        while (it9.hasNext()) {
                                            if (AbstractC5868ln2.x(lowerCase2, (String) it9.next(), false)) {
                                                enumC6382ni1 = EnumC6382ni1.O;
                                                break;
                                            }
                                        }
                                    }
                                } else if (AbstractC5868ln2.x(lowerCase2, (String) it8.next(), false)) {
                                    enumC6382ni1 = EnumC6382ni1.P;
                                }
                            }
                        } else {
                            it8 = list4.iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    listI = AbstractC6820pM.i("🥰", "😘", "❤️", "love you", "maan gayi");
                                    if (!listI.isEmpty()) {
                                        it9 = listI.iterator();
                                        while (it9.hasNext()) {
                                            if (AbstractC5868ln2.x(lowerCase2, (String) it9.next(), false)) {
                                                enumC6382ni1 = EnumC6382ni1.O;
                                                break;
                                            }
                                        }
                                    }
                                } else if (AbstractC5868ln2.x(lowerCase2, (String) it8.next(), false)) {
                                    enumC6382ni1 = EnumC6382ni1.P;
                                }
                            }
                        }
                    }
                } else if (AbstractC5868ln2.x(lowerCase2, (String) it12.next(), false)) {
                    enumC6382ni1 = EnumC6382ni1.Q;
                }
            }
        }
        C3937eb1 c3937eb8 = this.a;
        if (enumC6382ni1 != c3937eb8.m) {
            c3937eb8.m = enumC6382ni1;
            c3937eb8.c.getClass();
            C2544Yl2 c2544Yl2 = MayaForegroundService.M6;
            c2544Yl2.getClass();
            c2544Yl2.j(null, enumC6382ni1);
        }
        if (this.a.Z == null) {
            C3937eb1 c3937eb9 = this.a;
            c3937eb9.getClass();
            try {
                nu1 = c3937eb9.A.c(str);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Q50.O;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            c3937eb9.d0((List) nu1);
        }
    }

    @Override // defpackage.FM2
    public final void k() {
        if (this.a.g0.h0(new QA0(this, 14))) {
            return;
        }
        r();
    }

    @Override // defpackage.FM2
    public final void l(List list) {
        String lowerCase;
        String strS0;
        String str;
        int i = 3;
        C3937eb1 c3937eb1 = this.a;
        if (c3937eb1.Z != null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            C4468ga1 c4468ga1 = (C4468ga1) c3937eb1.q1.get(str2);
            if (c4468ga1 != null) {
                if (AbstractC3837eC2.b.contains(c4468ga1.a)) {
                    File file = AbstractC3806e6.a;
                    AbstractC0094Ax.v("LIVE cancel-stop tool=", c4468ga1.a, " asked=exempt family=-");
                } else {
                    c4468ga1.e = jCurrentTimeMillis;
                    c4468ga1.f = c3937eb1.m0;
                    N42 n42 = c4468ga1.c;
                    if (n42 != null) {
                        P42 p42 = P42.a;
                        M42 m42B = P42.b(jCurrentTimeMillis, str2, "server_cancel");
                        if (m42B.a == i && m42B.e.length() > 0) {
                            C5671l40 c5671l40 = c3937eb1.r1;
                            String str3 = m42B.d;
                            String str4 = m42B.e;
                            long j = m42B.c;
                            long j2 = c4468ga1.b;
                            long j3 = c4468ga1.f;
                            synchronized (c5671l40) {
                                if (str3.length() != 0 && str4.length() != 0 && j > 0) {
                                    AbstractC8159uM.w(c5671l40.c, new C5283jd(str3, str4, j, 1), true);
                                    c5671l40.c.h(new H40(str3, str4, j, j2, j3));
                                    while (true) {
                                        C8791wi c8791wi = c5671l40.c;
                                        if (c8791wi.Q <= c5671l40.b) {
                                            break;
                                        } else {
                                            c8791wi.o();
                                        }
                                    }
                                }
                            }
                        }
                        int i2 = m42B.a;
                        if (i2 == 1) {
                            i = 3;
                            str = "NO_TICKET";
                        } else if (i2 != 2) {
                            i = 3;
                            if (i2 != 3) {
                                throw null;
                            }
                            str = "TOO_LATE";
                        } else {
                            i = 3;
                            str = "WILL_STOP";
                        }
                        lowerCase = str.toLowerCase(Locale.ROOT);
                    } else {
                        c3937eb1 = c3937eb1;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                        if (AbstractC3837eC2.a.contains(c4468ga1.a)) {
                            c4468ga1.g = true;
                            SD0 sd0 = c4468ga1.d;
                            if (sd0 != null) {
                                sd0.g(null);
                            }
                            lowerCase = "job_cancelled";
                        } else {
                            lowerCase = "left_running";
                        }
                    }
                    File file2 = AbstractC3806e6.a;
                    String str5 = c4468ga1.a;
                    if (n42 == null || (strS0 = n42.s0()) == null || strS0.length() == 0) {
                        strS0 = "-";
                    }
                    AbstractC0094Ax.y(AbstractC0094Ax.n("LIVE cancel-stop tool=", str5, " asked=", lowerCase, " family="), strS0);
                    c3937eb1 = c3937eb1;
                    jCurrentTimeMillis = jCurrentTimeMillis;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0226  */
    @Override // defpackage.FM2
    public final void m() throws Throwable {
        String string;
        String strSubstring;
        String strSubstring2;
        String string2;
        boolean zU0;
        boolean z;
        Object nu1;
        this.a.n1.incrementAndGet();
        this.a.j0(true);
        C3937eb1 c3937eb1 = this.a;
        c3937eb1.g0.V(!c3937eb1.g0());
        boolean z2 = this.a.p0 || this.a.K;
        C0379Dq0 c0379Dq0 = this.a.z;
        synchronized (c0379Dq0) {
            C9607zk2 c9607zk2 = (C9607zk2) c0379Dq0.b.m();
            if (c9607zk2 != null && !Qg3.j(AbstractC5868ln2.N(c9607zk2.a))) {
                c0379Dq0.b.h(new C9607zk2(c9607zk2.b, " "));
            }
        }
        C3937eb1 c3937eb2 = this.a;
        if (z2) {
            c3937eb2.e0();
        } else {
            c3937eb2.d0(c3937eb2.A.d());
        }
        this.a.K = false;
        C3937eb1 c3937eb3 = this.a;
        c3937eb3.T.j = 1;
        c3937eb3.n0 = false;
        c3937eb3.o0 = false;
        c3937eb3.s0 = System.currentTimeMillis();
        this.a.Z();
        if (this.a.v) {
            C3937eb1.B(this.a);
        }
        C3937eb1 c3937eb4 = this.a;
        synchronized (c3937eb4.w0) {
            string = c3937eb4.w0.toString();
        }
        C8806wl1 c8806wl1 = C8806wl1.a;
        C8806wl1.b(string, K42.a());
        int i = this.a.f1;
        if (i < 0) {
            strSubstring = null;
        } else {
            int length = string.length();
            if (i > length) {
                i = length;
            }
            strSubstring = string.substring(i);
        }
        this.a.f1 = -1;
        int i2 = this.a.g1;
        if (i2 < 0) {
            strSubstring2 = null;
        } else {
            int length2 = string.length();
            if (i2 > length2) {
                i2 = length2;
            }
            strSubstring2 = string.substring(i2);
        }
        this.a.g1 = -1;
        boolean z3 = this.a.h1;
        this.a.h1 = false;
        C3937eb1 c3937eb5 = this.a;
        synchronized (c3937eb5.J) {
            string2 = c3937eb5.J.toString();
        }
        String str = AbstractC8011tn2.o(string2) ? null : string2;
        C7733sl0 c7733sl0 = this.a.R;
        if (c7733sl0 != null) {
            C8001tl0 c8001tl0A = c7733sl0.a(System.currentTimeMillis(), !AbstractC8011tn2.o(string), z2);
            if (c8001tl0A != null) {
                C3937eb1 c3937eb6 = this.a;
                AbstractC5030if3.f(c3937eb6.l, null, 0, new C8753wa1(c3937eb6, c8001tl0A, null), 3);
            }
        }
        this.a.Q0 = true;
        C3937eb1 c3937eb7 = this.a;
        c3937eb7.getClass();
        try {
            zU0 = c3937eb7.u0();
        } catch (Throwable th) {
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.v("TOOLTEXT fault ", th.getClass().getSimpleName(), " at turn end");
            zU0 = false;
        }
        if (zU0) {
            C3937eb1 c3937eb8 = this.a;
            synchronized (c3937eb8.w0) {
                c3937eb8.w0.setLength(0);
            }
            if (this.a.P0) {
                AbstractC3806e6.c("CLAIM followup tool via=rescue");
            }
            this.a.P0 = false;
        } else {
            C3937eb1.g(this.a);
        }
        C3937eb1.f(this.a);
        if (this.a.Z == null && !z2) {
            try {
                nu1 = AbstractC5868ln2.s0(this.a.m0(string, false).a).toString();
            } catch (Throwable th2) {
                nu1 = new NU1(th2);
            }
            if (nu1 instanceof NU1) {
                nu1 = "";
            }
            String str2 = (String) nu1;
            if (str2.length() > 0) {
                try {
                    C3937eb1.k(this.a, str2);
                } catch (Throwable unused) {
                }
                try {
                    C3937eb1.j(this.a, str2);
                } catch (Throwable unused2) {
                }
                try {
                    C3937eb1.l(this.a, str2);
                } catch (Throwable unused3) {
                }
            }
        }
        if (!zU0) {
            C3937eb1.i(this.a, string);
        }
        boolean z4 = this.a.R0;
        if (zU0) {
            z = false;
        } else {
            C3937eb1 c3937eb9 = this.a;
            if (c3937eb9.Z != null || AbstractC8011tn2.o(string)) {
                z = false;
            } else {
                boolean z5 = !AbstractC2894ag3.b(strSubstring2, strSubstring);
                Set set = AbstractC1916Sk2.a;
                if (!AbstractC1916Sk2.i(strSubstring == null ? string : strSubstring)) {
                    if (z5) {
                        if (!AbstractC1916Sk2.i(strSubstring2 == null ? string : strSubstring2)) {
                        }
                    }
                    z = false;
                }
                long j = C4133fJ2.b.get();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String strD = str == null ? UH0.d(UH0.a, 60000L, 2) : str;
                C2020Tk2 c2020Tk2 = c3937eb9.l1;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                z = false;
                c3937eb9.l1 = AbstractC5030if3.f(c3937eb9.l, null, 0, new C0004Aa1(c3937eb9, jElapsedRealtime, j, string, strSubstring, z4, z2, strD, z3, strSubstring2, z5, null), 3);
            }
        }
        this.a.Q0 = z;
        C3937eb1.n(this.a);
        this.a.K0++;
        if (this.a.R0) {
            this.a.R0 = false;
            C3937eb1 c3937eb10 = this.a;
            c3937eb10.M();
            c3937eb10.P0 = true;
            AbstractC3806e6.c("CLAIM followup armed");
        }
        this.a.D0(EnumC5004ia1.Q);
        C6119mj1 c6119mj1 = this.a.c0;
        if (c6119mj1 != null) {
            C5441kC0 c5441kC0 = c6119mj1.u;
            c5441kC0.b = Math.min(1.0f, c5441kC0.b + 0.25f);
        }
    }

    @Override // defpackage.FM2
    public final void n(String str, List list, boolean z) {
        if (this.a.K) {
            return;
        }
        C3937eb1 c3937eb1 = this.a;
        c3937eb1.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (c3937eb1.B) {
            c3937eb1.B.c(str.length(), list, c3937eb1.g0.Y1.get(), jElapsedRealtime, z, new C2862aa1(c3937eb1, 13));
            if (!c3937eb1.B.b() && c3937eb1.D == null) {
                c3937eb1.D = AbstractC5030if3.f(c3937eb1.l, null, 0, new C1355Na1(c3937eb1, null), 3);
            }
        }
    }

    @Override // defpackage.FM2
    public final void o(String str) throws JSONException {
        C3937eb1.F(this.a, str, true);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:122:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:135:0x0208  */
    /* JADX WARN: Code duplicated, block: B:138:0x020f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0212 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0214 A[Catch: all -> 0x021c, TryCatch #3 {all -> 0x021c, blocks: (B:124:0x01d4, B:136:0x0209, B:141:0x0214, B:144:0x021f, B:145:0x0224, B:147:0x0227, B:150:0x0232, B:152:0x023c, B:153:0x0243, B:155:0x024f, B:157:0x0265, B:158:0x0277, B:129:0x01f0, B:132:0x01fd), top: B:248:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x021f A[Catch: all -> 0x021c, TryCatch #3 {all -> 0x021c, blocks: (B:124:0x01d4, B:136:0x0209, B:141:0x0214, B:144:0x021f, B:145:0x0224, B:147:0x0227, B:150:0x0232, B:152:0x023c, B:153:0x0243, B:155:0x024f, B:157:0x0265, B:158:0x0277, B:129:0x01f0, B:132:0x01fd), top: B:248:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0225 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x0227 A[Catch: all -> 0x021c, TRY_LEAVE, TryCatch #3 {all -> 0x021c, blocks: (B:124:0x01d4, B:136:0x0209, B:141:0x0214, B:144:0x021f, B:145:0x0224, B:147:0x0227, B:150:0x0232, B:152:0x023c, B:153:0x0243, B:155:0x024f, B:157:0x0265, B:158:0x0277, B:129:0x01f0, B:132:0x01fd), top: B:248:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0232 A[Catch: all -> 0x021c, TRY_ENTER, TryCatch #3 {all -> 0x021c, blocks: (B:124:0x01d4, B:136:0x0209, B:141:0x0214, B:144:0x021f, B:145:0x0224, B:147:0x0227, B:150:0x0232, B:152:0x023c, B:153:0x0243, B:155:0x024f, B:157:0x0265, B:158:0x0277, B:129:0x01f0, B:132:0x01fd), top: B:248:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x023c A[Catch: all -> 0x021c, TryCatch #3 {all -> 0x021c, blocks: (B:124:0x01d4, B:136:0x0209, B:141:0x0214, B:144:0x021f, B:145:0x0224, B:147:0x0227, B:150:0x0232, B:152:0x023c, B:153:0x0243, B:155:0x024f, B:157:0x0265, B:158:0x0277, B:129:0x01f0, B:132:0x01fd), top: B:248:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0243 A[Catch: all -> 0x021c, TryCatch #3 {all -> 0x021c, blocks: (B:124:0x01d4, B:136:0x0209, B:141:0x0214, B:144:0x021f, B:145:0x0224, B:147:0x0227, B:150:0x0232, B:152:0x023c, B:153:0x0243, B:155:0x024f, B:157:0x0265, B:158:0x0277, B:129:0x01f0, B:132:0x01fd), top: B:248:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x024f A[Catch: all -> 0x021c, TryCatch #3 {all -> 0x021c, blocks: (B:124:0x01d4, B:136:0x0209, B:141:0x0214, B:144:0x021f, B:145:0x0224, B:147:0x0227, B:150:0x0232, B:152:0x023c, B:153:0x0243, B:155:0x024f, B:157:0x0265, B:158:0x0277, B:129:0x01f0, B:132:0x01fd), top: B:248:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0265 A[Catch: all -> 0x021c, TryCatch #3 {all -> 0x021c, blocks: (B:124:0x01d4, B:136:0x0209, B:141:0x0214, B:144:0x021f, B:145:0x0224, B:147:0x0227, B:150:0x0232, B:152:0x023c, B:153:0x0243, B:155:0x024f, B:157:0x0265, B:158:0x0277, B:129:0x01f0, B:132:0x01fd), top: B:248:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0277 A[Catch: all -> 0x021c, TRY_LEAVE, TryCatch #3 {all -> 0x021c, blocks: (B:124:0x01d4, B:136:0x0209, B:141:0x0214, B:144:0x021f, B:145:0x0224, B:147:0x0227, B:150:0x0232, B:152:0x023c, B:153:0x0243, B:155:0x024f, B:157:0x0265, B:158:0x0277, B:129:0x01f0, B:132:0x01fd), top: B:248:0x01d4 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0290  */
    /* JADX WARN: Code duplicated, block: B:164:0x0293  */
    /* JADX WARN: Code duplicated, block: B:168:0x02a1 A[Catch: all -> 0x0308, TryCatch #2 {, blocks: (B:166:0x029c, B:168:0x02a1, B:175:0x02af, B:177:0x02bd, B:179:0x02c5, B:184:0x02d0, B:186:0x02e2, B:188:0x02e8, B:193:0x02f6, B:198:0x030b, B:205:0x0316, B:207:0x0321, B:208:0x0325, B:210:0x0331, B:213:0x0339, B:215:0x033e, B:217:0x0346, B:220:0x0352, B:223:0x035a, B:225:0x035e, B:226:0x0363, B:228:0x0370), top: B:247:0x029c }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0382  */
    /* JADX WARN: Code duplicated, block: B:247:0x029c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x01d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0112  */
    @Override // defpackage.FM2
    public final void p(int i, long j, String str, boolean z) {
        int i2;
        C5930m21 c5930m21;
        C7622sL2 c7622sL2;
        C5930m21 c5930m22;
        EnumC3887eP0 enumC3887eP0;
        EnumC3887eP0 enumC3887eP1;
        MayaForegroundService mayaForegroundService;
        A70 a70;
        boolean z2;
        String string;
        Locale locale;
        int i3;
        int iC;
        C3085bP0 c3085bP0;
        C3085bP0 c3085bP1;
        int i4;
        int i5;
        C3085bP0 c3085bP2;
        XO0 xo0;
        MayaForegroundService mayaForegroundService2;
        OO0 oo0;
        C4423gP0 c4423gP0;
        int i6;
        int i7;
        XO0 xo1;
        int i8;
        boolean z3;
        C5930m21 c5930m23 = this.a.c;
        MayaForegroundService mayaForegroundService3 = c5930m23.a;
        XO0 xo2 = mayaForegroundService3.j3;
        mayaForegroundService3.q2 = Rh3.c(i, j, str, false, z, !((xo2 == null || xo2.X) ? false : true));
        boolean z4 = DO0.a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AtomicReference atomicReference = DO0.b;
        CO0 co0 = (CO0) atomicReference.get();
        if (co0 != null) {
            long j2 = co0.c;
            if (jElapsedRealtime - j2 > 10000 || jElapsedRealtime < j2) {
                while (!atomicReference.compareAndSet(co0, null) && atomicReference.get() == co0) {
                }
            } else if (co0.a == i && AbstractC2894ag3.b(co0.b, str)) {
                do {
                    if (atomicReference.compareAndSet(co0, null)) {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("LIVE blocking refused -> reconnect action=ROUTINE was=" + c5930m23.a.q2);
                        c5930m23.a.q2 = EnumC3887eP0.P;
                        break;
                    }
                } while (atomicReference.get() == co0);
            }
        }
        if (AbstractC5868ln2.x(str, "setup-unanswered", true)) {
            C3022b92 c3022b92 = C3022b92.l;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            synchronized (c3022b92) {
                try {
                    c3022b92.b++;
                    int i9 = c3022b92.j;
                    if (i9 == 0) {
                        long j3 = c3022b92.d;
                        if (j3 != Long.MIN_VALUE) {
                            jElapsedRealtime2 = j3;
                        }
                        c3022b92.g = jElapsedRealtime2;
                        c3022b92.h = 1;
                        c3022b92.i = c3022b92.e;
                        c3022b92.k = c3022b92.f ? 1 : 0;
                    }
                    c3022b92.j = i9 + 1;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c5930m23.a.r2 = str;
        c5930m23.a.s2 = i;
        if (i != 0) {
            i2 = 1;
        } else {
            Locale locale2 = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale2);
            if (AbstractC8011tn2.u(AbstractC5868ln2.w0(str).toString().toLowerCase(locale2), "open-timeout", false) || AbstractC5868ln2.x(lowerCase, "unable to resolve host", false) || AbstractC5868ln2.x(lowerCase, "failed to connect", false)) {
                i2 = 2;
            } else if (AbstractC8011tn2.u(lowerCase, "liveness setup-unanswered", false)) {
                i2 = 3;
            } else if (!z) {
                i2 = 2;
            } else if (AbstractC8011tn2.u(lowerCase, "liveness ", false)) {
                i2 = 5;
            } else {
                i2 = AbstractC5868ln2.x(lowerCase, "pong", false) ? 4 : 6;
            }
        }
        int iC2 = AbstractC0094Ax.C(i2);
        if (iC2 == 0) {
            c5930m23.a.Q5 = 0;
        } else if (iC2 != 1) {
            c5930m23.a.Q5 = i2;
            c5930m23.a.S2 = SystemClock.elapsedRealtime();
        }
        MayaForegroundService mayaForegroundService4 = c5930m23.a;
        if (mayaForegroundService4.q2 == EnumC3887eP0.T) {
            H53 h53 = H53.Z;
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            synchronized (h53) {
                c7622sL2 = H53.a0;
                if (c7622sL2 == null) {
                    c7622sL2 = null;
                    c5930m21 = c5930m23;
                } else {
                    H53.a0 = null;
                    if (c7622sL2.a == i && AbstractC2894ag3.b(c7622sL2.b, str) && (z3 = c7622sL2.c) == z) {
                        c5930m21 = c5930m23;
                        long j4 = jElapsedRealtime3 - c7622sL2.h;
                        if (0 <= j4 && j4 < 3001) {
                            int i10 = c7622sL2.a;
                            String str2 = c7622sL2.b;
                            boolean z5 = c7622sL2.d;
                            int i11 = c7622sL2.e;
                            if (i10 != 1007 || !z3 || !z5 || i11 <= 0 || !AbstractC5868ln2.x(str2.toLowerCase(Locale.ROOT), "invalid argument", false)) {
                                c7622sL2 = null;
                            }
                        }
                    } else {
                        c5930m21 = c5930m23;
                    }
                }
            }
            mayaForegroundService4.E2 = c7622sL2;
            c5930m22 = c5930m21;
            enumC3887eP0 = c5930m22.a.q2;
            enumC3887eP1 = EnumC3887eP0.O;
            if (enumC3887eP0 != enumC3887eP1) {
                c5930m22.a.K4 = System.currentTimeMillis();
            }
            mayaForegroundService = c5930m22.a;
            if (mayaForegroundService.q2 == enumC3887eP1) {
                c3085bP1 = null;
            } else {
                MayaForegroundService mayaForegroundService5 = c5930m22.a;
                a70 = mayaForegroundService5.z2;
                z2 = mayaForegroundService5.J2;
                synchronized (a70) {
                    try {
                        string = AbstractC5868ln2.w0(str).toString();
                        locale = Locale.ROOT;
                        if (!AbstractC8011tn2.u(string.toLowerCase(locale), "open-timeout", false)) {
                            i3 = 2;
                        } else if (i == 0 || z) {
                            i3 = 1;
                        } else {
                            String lowerCase2 = str.toLowerCase(locale);
                            if (AbstractC5868ln2.x(lowerCase2, "failed to connect to", false)) {
                                i3 = 2;
                            } else if (AbstractC5868ln2.x(lowerCase2, "unable to resolve host", false)) {
                                i3 = 3;
                            } else {
                                i3 = 1;
                            }
                        }
                        iC = AbstractC0094Ax.C(i3);
                        if (iC != 0) {
                            a70.a();
                            c3085bP0 = new C3085bP0(1, 0);
                        } else if (iC == 1) {
                            if (iC == 2) {
                                throw new C6288nN();
                            }
                            c3085bP0 = new C3085bP0(2, a70.b);
                        } else if (z2) {
                            i4 = a70.b + 1;
                            a70.b = i4;
                            i5 = a70.a;
                            if (i4 < i5) {
                                c3085bP0 = new C3085bP0(4, i4);
                            } else {
                                if (a70.c) {
                                    c3085bP2 = new C3085bP0(AbstractC9316yf3.f(60000 << AbstractC9316yf3.i(i4 - i5, 0, 10), 300000L), 6, i4);
                                } else {
                                    a70.c = true;
                                    c3085bP2 = new C3085bP0(AbstractC9316yf3.f(60000 << AbstractC9316yf3.i(i4 - i5, 0, 10), 300000L), 5, i4);
                                }
                                c3085bP0 = c3085bP2;
                            }
                        } else {
                            c3085bP0 = new C3085bP0(3, a70.b);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                c3085bP1 = c3085bP0;
            }
            mayaForegroundService.A2 = c3085bP1;
            c5930m22.a.M2 = 0;
            xo0 = c5930m22.a.w2;
            mayaForegroundService2 = c5930m22.a;
            if (xo0 == null) {
                i7 = 1;
            } else {
                oo0 = OO0.j;
                XO0 xo3 = mayaForegroundService2.j3;
                C4423gP0 c4423gP1 = AbstractC4691hP0.a;
                c4423gP0 = AbstractC4691hP0.a;
                synchronized (oo0) {
                    if (c4423gP0.a != 1) {
                        xo1 = XO0.FAST;
                        if (xo0 == xo1 || xo3 == null) {
                            i6 = 1;
                        } else {
                            if (i == 1011) {
                                String lowerCase3 = str.toLowerCase(Locale.ROOT);
                                if (AbstractC5868ln2.x(lowerCase3, "internal error", false) || AbstractC5868ln2.x(lowerCase3, "currently unavailable", false) || AbstractC5868ln2.x(lowerCase3, "deadline expired", false)) {
                                    long jLongValue = ((Number) oo0.a.a()).longValue();
                                    if (oo0.b() && xo3 == OO0.a(c4423gP0)) {
                                        int i12 = oo0.f + 1;
                                        oo0.f = i12;
                                        if (i12 >= c4423gP0.b) {
                                            oo0.b = 0L;
                                            oo0.f = 0;
                                            oo0.d = 0;
                                            oo0.g = false;
                                            oo0.i = jLongValue + 600000;
                                            i7 = 4;
                                        }
                                    } else {
                                        XO0 xo4 = c4423gP0.e;
                                        if (xo4 != null) {
                                            xo1 = xo4;
                                        }
                                        if (xo3 == xo1) {
                                            if (jLongValue - oo0.e > 180000) {
                                                oo0.d = 0;
                                                oo0.g = false;
                                            }
                                            int i13 = oo0.d + 1;
                                            oo0.d = i13;
                                            oo0.e = jLongValue;
                                            if (i13 < c4423gP0.b || jLongValue < oo0.i) {
                                                i6 = 1;
                                                i7 = i6;
                                            } else {
                                                if (c4423gP0.a == 3 || (oo0.c > 0 && jLongValue - oo0.c < 43200000)) {
                                                    oo0.b = jLongValue + c4423gP0.c;
                                                    oo0.d = 0;
                                                    oo0.f = 0;
                                                    oo0.g = false;
                                                } else {
                                                    if (jLongValue < oo0.h) {
                                                        i8 = 1;
                                                    } else if (oo0.g) {
                                                        oo0.b = jLongValue + c4423gP0.c;
                                                        oo0.d = 0;
                                                        oo0.f = 0;
                                                        oo0.g = false;
                                                    } else {
                                                        oo0.g = true;
                                                        i8 = 2;
                                                    }
                                                    i7 = i8;
                                                }
                                                i8 = 3;
                                                i7 = i8;
                                            }
                                        }
                                    }
                                }
                                i7 = 1;
                            }
                            i7 = 1;
                        }
                    } else {
                        i6 = 1;
                    }
                    i7 = i6;
                }
            }
            mayaForegroundService2.P5 = i7;
            c5930m22.a.t2 = System.currentTimeMillis();
            Objects.toString(c5930m22.a.q2);
            this.a.D0(EnumC5004ia1.O);
        }
        c5930m21 = c5930m23;
        c7622sL2 = null;
        mayaForegroundService4.E2 = c7622sL2;
        c5930m22 = c5930m21;
        enumC3887eP0 = c5930m22.a.q2;
        enumC3887eP1 = EnumC3887eP0.O;
        if (enumC3887eP0 != enumC3887eP1) {
            c5930m22.a.K4 = System.currentTimeMillis();
        }
        mayaForegroundService = c5930m22.a;
        if (mayaForegroundService.q2 == enumC3887eP1) {
            c3085bP1 = null;
        } else {
            MayaForegroundService mayaForegroundService6 = c5930m22.a;
            a70 = mayaForegroundService6.z2;
            z2 = mayaForegroundService6.J2;
            synchronized (a70) {
                string = AbstractC5868ln2.w0(str).toString();
                locale = Locale.ROOT;
                if (!AbstractC8011tn2.u(string.toLowerCase(locale), "open-timeout", false)) {
                    i3 = 2;
                } else if (i == 0) {
                    i3 = 1;
                } else {
                    i3 = 1;
                }
                iC = AbstractC0094Ax.C(i3);
                if (iC != 0) {
                    a70.a();
                    c3085bP0 = new C3085bP0(1, 0);
                } else if (iC == 1) {
                    if (z2) {
                        c3085bP0 = new C3085bP0(3, a70.b);
                    } else {
                        i4 = a70.b + 1;
                        a70.b = i4;
                        i5 = a70.a;
                        if (i4 < i5) {
                            c3085bP0 = new C3085bP0(4, i4);
                        } else {
                            if (a70.c) {
                                a70.c = true;
                                c3085bP2 = new C3085bP0(AbstractC9316yf3.f(60000 << AbstractC9316yf3.i(i4 - i5, 0, 10), 300000L), 5, i4);
                            } else {
                                c3085bP2 = new C3085bP0(AbstractC9316yf3.f(60000 << AbstractC9316yf3.i(i4 - i5, 0, 10), 300000L), 6, i4);
                            }
                            c3085bP0 = c3085bP2;
                        }
                    }
                    c3085bP1 = c3085bP0;
                } else {
                    if (iC == 2) {
                        throw new C6288nN();
                    }
                    c3085bP0 = new C3085bP0(2, a70.b);
                }
                c3085bP1 = c3085bP0;
            }
        }
        mayaForegroundService.A2 = c3085bP1;
        c5930m22.a.M2 = 0;
        xo0 = c5930m22.a.w2;
        mayaForegroundService2 = c5930m22.a;
        if (xo0 == null) {
            i7 = 1;
        } else {
            oo0 = OO0.j;
            XO0 xo5 = mayaForegroundService2.j3;
            C4423gP0 c4423gP2 = AbstractC4691hP0.a;
            c4423gP0 = AbstractC4691hP0.a;
            synchronized (oo0) {
                if (c4423gP0.a != 1) {
                    xo1 = XO0.FAST;
                    if (xo0 == xo1) {
                    }
                    i6 = 1;
                } else {
                    i6 = 1;
                }
                i7 = i6;
            }
        }
        mayaForegroundService2.P5 = i7;
        c5930m22.a.t2 = System.currentTimeMillis();
        Objects.toString(c5930m22.a.q2);
        this.a.D0(EnumC5004ia1.O);
    }

    @Override // defpackage.FM2
    public final void q(String str) throws JSONException {
        C3937eb1.F(this.a, str, false);
    }

    public final void r() {
        this.a.y0 = true;
        this.a.K0++;
        this.a.g0.Y();
        this.a.g0.V(false);
        C3937eb1 c3937eb1 = this.a;
        c3937eb1.p0 = true;
        c3937eb1.n0 = false;
        c3937eb1.o0 = false;
        c3937eb1.s0 = System.currentTimeMillis();
        this.a.e0();
        if (this.a.v) {
            this.a.w = true;
            this.a.n = 0L;
        }
        this.a.K = false;
        C3937eb1 c3937eb2 = this.a;
        c3937eb2.T.j = 1;
        c3937eb2.Z();
        this.a.D0(EnumC5004ia1.Q);
    }
}
