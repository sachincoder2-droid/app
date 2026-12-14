package defpackage;

import android.graphics.Bitmap;
import android.media.Image;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class Mb3 {
    public static boolean j = true;
    public final C2137Uo d;
    public final Oc3 e;
    public final Ei3 f;
    public final YJ1 g;
    public boolean i;
    public final AtomicInteger b = new AtomicInteger(0);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final C2881ae0 a = new C2881ae0(4, false);
    public final C1517Op h = new C1517Op();

    public Mb3(C4771hh1 c4771hh1, C2137Uo c2137Uo, Oc3 oc3, Ei3 ei3) {
        Je3.i(c4771hh1, "MlKitContext can not be null");
        this.d = c2137Uo;
        this.e = oc3;
        this.f = ei3;
        this.g = new YJ1(c4771hh1.b());
    }

    public final C8795wi3 a(Executor executor, Callable callable, C1563Pa1 c1563Pa1) {
        if (this.b.get() <= 0) {
            throw new IllegalStateException();
        }
        if (((C8795wi3) c1563Pa1.P).h()) {
            C8795wi3 c8795wi3 = new C8795wi3();
            c8795wi3.m();
            return c8795wi3;
        }
        LS1 ls1 = new LS1(9);
        C2272Vv2 c2272Vv2 = new C2272Vv2((C1563Pa1) ls1.O);
        ExecutorC4072f52 executorC4072f52 = new ExecutorC4072f52(executor, c1563Pa1, ls1, c2272Vv2);
        this.a.m(new RunnableC2847aW2(this, c1563Pa1, ls1, callable, c2272Vv2), executorC4072f52);
        return c2272Vv2.a;
    }

    public final List b(NA0 na0) {
        ArrayList arrayListA;
        synchronized (this) {
            C1517Op c1517Op = this.h;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c1517Op.a(na0);
            try {
                arrayListA = this.e.a(na0);
                c(Uf3.NO_ERROR, jElapsedRealtime, na0, arrayListA);
                j = false;
            } catch (C5038ih1 e) {
                c(e.O == 14 ? Uf3.MODEL_NOT_DOWNLOADED : Uf3.UNKNOWN_ERROR, jElapsedRealtime, na0, null);
                throw e;
            }
        }
        return arrayListA;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0051 A[SYNTHETIC] */
    public final void c(final Uf3 uf3, long j2, final NA0 na0, List list) {
        EnumC3964eg3 enumC3964eg3;
        EnumC4232fg3 enumC4232fg3;
        final C1018Ju c1018Ju = new C1018Ju();
        final C1018Ju c1018Ju2 = new C1018Ju();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1929So c1929So = (C1929So) it.next();
                int iH = c1929So.a.h();
                int i = -1;
                if (iH <= 4096) {
                    if (iH != 0) {
                    }
                    enumC3964eg3 = (EnumC3964eg3) I03.a.get(i);
                    if (enumC3964eg3 == null) {
                        enumC3964eg3 = EnumC3964eg3.FORMAT_UNKNOWN;
                    }
                    c1018Ju.b(enumC3964eg3);
                    enumC4232fg3 = (EnumC4232fg3) I03.b.get(c1929So.a.l());
                    if (enumC4232fg3 == null) {
                        enumC4232fg3 = EnumC4232fg3.TYPE_UNKNOWN;
                    }
                    c1018Ju2.b(enumC4232fg3);
                } else {
                    iH = -1;
                }
                i = iH;
                enumC3964eg3 = (EnumC3964eg3) I03.a.get(i);
                if (enumC3964eg3 == null) {
                    enumC3964eg3 = EnumC3964eg3.FORMAT_UNKNOWN;
                }
                c1018Ju.b(enumC3964eg3);
                enumC4232fg3 = (EnumC4232fg3) I03.b.get(c1929So.a.l());
                if (enumC4232fg3 == null) {
                    enumC4232fg3 = EnumC4232fg3.TYPE_UNKNOWN;
                }
                c1018Ju2.b(enumC4232fg3);
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        this.f.b(new Di3() { // from class: s93
            @Override // defpackage.Di3
            public final C0991Jn0 a() {
                int iLimit;
                EnumC9584zf3 enumC9584zf3;
                Mb3 mb3 = this.a;
                long j3 = jElapsedRealtime;
                Uf3 uf4 = uf3;
                C1018Ju c1018Ju3 = c1018Ju;
                C1018Ju c1018Ju4 = c1018Ju2;
                NA0 na1 = na0;
                mb3.getClass();
                C8890x5 c8890x5 = new C8890x5(19, false);
                C8890x5 c8890x6 = new C8890x5(18, false);
                c8890x6.b = Long.valueOf(j3 & Long.MAX_VALUE);
                c8890x6.c = uf4;
                c8890x6.d = Boolean.valueOf(Mb3.j);
                Boolean bool = Boolean.TRUE;
                c8890x6.e = bool;
                c8890x6.f = bool;
                c8890x5.b = new Ef3(c8890x6);
                c8890x5.c = I03.a(mb3.d);
                c8890x5.d = c1018Ju3.e();
                c8890x5.e = c1018Ju4.e();
                int i2 = na1.f;
                if (i2 == -1) {
                    Bitmap bitmap = na1.a;
                    Je3.h(bitmap);
                    iLimit = bitmap.getAllocationByteCount();
                } else {
                    if (i2 == 17 || i2 == 842094169) {
                        Je3.h(null);
                        throw null;
                    }
                    if (i2 != 35) {
                        iLimit = 0;
                    } else {
                        Image.Plane[] planeArrA = na1.a();
                        Je3.h(planeArrA);
                        iLimit = (planeArrA[0].getBuffer().limit() * 3) / 2;
                    }
                }
                RA0 ra0 = new RA0(22, false);
                if (i2 == -1) {
                    enumC9584zf3 = EnumC9584zf3.BITMAP;
                } else if (i2 == 35) {
                    enumC9584zf3 = EnumC9584zf3.YUV_420_888;
                } else if (i2 == 842094169) {
                    enumC9584zf3 = EnumC9584zf3.YV12;
                } else if (i2 != 16) {
                    enumC9584zf3 = i2 != 17 ? EnumC9584zf3.UNKNOWN_FORMAT : EnumC9584zf3.NV21;
                } else {
                    enumC9584zf3 = EnumC9584zf3.NV16;
                }
                ra0.P = enumC9584zf3;
                ra0.Q = Integer.valueOf(Integer.MAX_VALUE & iLimit);
                c8890x5.f = new Af3(ra0);
                C4561gv1 c4561gv1 = new C4561gv1();
                c4561gv1.c = mb3.i ? Tf3.TYPE_THICK : Tf3.TYPE_THIN;
                c4561gv1.d = new C4768hg3(c8890x5);
                return new C0991Jn0(c4561gv1, 0);
            }
        }, Vf3.ON_DEVICE_BARCODE_DETECT);
        C8890x5 c8890x5 = new C8890x5(17, false);
        c8890x5.b = uf3;
        c8890x5.c = Boolean.valueOf(j);
        c8890x5.d = I03.a(this.d);
        c8890x5.e = c1018Ju.e();
        c8890x5.f = c1018Ju2.e();
        final C7019q53 c7019q53 = new C7019q53(c8890x5);
        final C2659Zo1 c2659Zo1 = new C2659Zo1(this, 17);
        final Ei3 ei3 = this.f;
        X63.O.execute(new Runnable() { // from class: Ci3
            {
                Vf3 vf3 = Vf3.UNKNOWN_EVENT;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Ei3 ei4 = ei3;
                HashMap map = ei4.j;
                Vf3 vf3 = Vf3.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
                if (!map.containsKey(vf3)) {
                    map.put(vf3, new F13());
                }
                ((F13) map.get(vf3)).e(c7019q53, Long.valueOf(jElapsedRealtime));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                if (ei4.d(vf3, jElapsedRealtime2)) {
                    ei4.i.put(vf3, Long.valueOf(jElapsedRealtime2));
                    X63.O.execute(new RunnableC4166fS(ei4, c2659Zo1));
                }
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = this.i;
        long j3 = jCurrentTimeMillis - jElapsedRealtime;
        YJ1 yj1 = this.g;
        int i2 = true != z ? 24301 : 24302;
        int i3 = uf3.O;
        synchronized (yj1) {
            AtomicLong atomicLong = (AtomicLong) yj1.Q;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() != -1 && jElapsedRealtime2 - ((AtomicLong) yj1.Q).get() <= TimeUnit.MINUTES.toMillis(30L)) {
                return;
            }
            C8795wi3 c8795wi3D = ((C3929eZ2) yj1.P).d(new C5636kw2(0, Arrays.asList(new C3962eg1(i2, i3, 0, j3, jCurrentTimeMillis, null, null, 0, -1))));
            C1704Qj2 c1704Qj2 = new C1704Qj2(yj1, jElapsedRealtime2);
            c8795wi3D.getClass();
            c8795wi3D.b(AbstractC2376Wv2.a, c1704Qj2);
        }
    }
}
