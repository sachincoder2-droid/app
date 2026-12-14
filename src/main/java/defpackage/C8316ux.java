package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.ImageWriter;
import android.os.Looper;
import android.util.ArrayMap;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: ux, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8316ux implements InterfaceC0202By {
    public final C7780sx O;
    public final Executor P;
    public final Object Q = new Object();
    public final C9124xy R;
    public final LS1 S;
    public final C5946m52 T;
    public final C8777wf0 U;
    public final QJ V;
    public final U70 W;
    public final C9431z6 X;
    public final C7942tY2 Y;
    public final C6173mx Z;
    public final C2277Vx a0;
    public int b0;
    public volatile boolean c0;
    public volatile int d0;
    public final C6666om0 e0;
    public final C1909Sj f0;
    public final AtomicLong g0;
    public volatile InterfaceFutureC7364rO0 h0;
    public int i0;
    public long j0;
    public final C7512rx k0;

    public C8316ux(C9124xy c9124xy, ExecutorC3804e52 executorC3804e52, LS1 ls1, KA ka) {
        C5946m52 c5946m52 = new C5946m52();
        this.T = c5946m52;
        this.b0 = 0;
        this.c0 = false;
        this.d0 = 2;
        this.g0 = new AtomicLong(0L);
        this.h0 = C0831Hz0.Q;
        this.i0 = 1;
        this.j0 = 0L;
        C7512rx c7512rx = new C7512rx();
        c7512rx.b = new HashSet();
        c7512rx.c = new ArrayMap();
        this.k0 = c7512rx;
        this.R = c9124xy;
        this.S = ls1;
        this.P = executorC3804e52;
        C7780sx c7780sx = new C7780sx(executorC3804e52);
        this.O = c7780sx;
        c5946m52.b.c = this.i0;
        c5946m52.b.b(new C5968mA(c7780sx));
        c5946m52.b.b(c7512rx);
        this.X = new C9431z6(this);
        this.U = new C8777wf0(this);
        this.V = new QJ(this, c9124xy);
        this.W = new U70(this, c9124xy);
        this.Y = new C7942tY2(c9124xy);
        this.e0 = new C6666om0(ka, 5);
        this.f0 = new C1909Sj(ka, 0);
        this.Z = new C6173mx(this, executorC3804e52);
        this.a0 = new C2277Vx(this, c9124xy, ka, executorC3804e52);
        executorC3804e52.execute(new RunnableC6709ox(this, 0));
    }

    public static boolean i(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean l(TotalCaptureResult totalCaptureResult, long j) {
        Long l;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof C2464Xr2) && (l = (Long) ((C2464Xr2) tag).a.get("CameraControlSessionUpdateId")) != null && l.longValue() >= j;
    }

    public final void a(InterfaceC8048tx interfaceC8048tx) {
        ((HashSet) this.O.b).add(interfaceC8048tx);
    }

    @Override // defpackage.InterfaceC0202By
    public final LQ b() {
        return this.Z.a();
    }

    public final void c() {
        synchronized (this.Q) {
            try {
                int i = this.b0;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.b0 = i - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(boolean z) {
        this.c0 = z;
        if (!z) {
            C6236nA c6236nA = new C6236nA();
            c6236nA.c = this.i0;
            int i = 1;
            c6236nA.f = true;
            C2911ak1 c2911ak1G = C2911ak1.g();
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            int[] iArr = (int[]) this.R.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
            if (iArr == null || (!i(1, iArr) && !i(1, iArr))) {
                i = 0;
            }
            c2911ak1G.p(C3500cy.N(key), Integer.valueOf(i));
            c2911ak1G.p(C3500cy.N(CaptureRequest.FLASH_MODE), 0);
            c6236nA.c(new C3500cy(C7239qv1.e(c2911ak1G), 14));
            p(Collections.singletonList(c6236nA.d()));
        }
        q();
    }

    @Override // defpackage.InterfaceC0202By
    public final void e(LQ lq) {
        C6173mx c6173mx = this.Z;
        C7239qv1 c7239qv1E = C7239qv1.e(C7575sA.d(lq).b);
        synchronized (c6173mx.e) {
            try {
                for (C0358Dl c0358Dl : c7239qv1E.f()) {
                    c6173mx.f.b.p(c0358Dl, c7239qv1E.h(c0358Dl));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Z03.h(Kf3.i(new C5369jx(c6173mx, 0))).a(new RunnableC9441z8(1), AbstractC3162bg3.b());
    }

    @Override // defpackage.InterfaceC0202By
    public final void f() {
        C6173mx c6173mx = this.Z;
        synchronized (c6173mx.e) {
            c6173mx.f = new C2965ay(0);
        }
        Z03.h(Kf3.i(new C5369jx(c6173mx, 1))).a(new RunnableC9441z8(1), AbstractC3162bg3.b());
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    /* JADX WARN: Code duplicated, block: B:34:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:55:0x0101 A[LOOP:0: B:53:0x00fb->B:55:0x0101, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final C6750p52 g() {
        int[] iArr;
        int[] iArr2;
        C5062in c5062in;
        C3500cy c3500cyA;
        Object objD;
        C5946m52 c5946m52 = this.T;
        c5946m52.b.c = this.i0;
        C2965ay c2965ay = new C2965ay(0);
        int i = 1;
        c2965ay.c(CaptureRequest.CONTROL_MODE, 1);
        C8777wf0 c8777wf0 = this.U;
        c8777wf0.getClass();
        int i2 = 3;
        c2965ay.c(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(c8777wf0.a.h(c8777wf0.c != 3 ? 4 : 3)));
        MeteringRectangle[] meteringRectangleArr = c8777wf0.e;
        if (meteringRectangleArr.length != 0) {
            c2965ay.c(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
        }
        MeteringRectangle[] meteringRectangleArr2 = c8777wf0.f;
        if (meteringRectangleArr2.length != 0) {
            c2965ay.c(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2);
        }
        MeteringRectangle[] meteringRectangleArr3 = c8777wf0.g;
        if (meteringRectangleArr3.length != 0) {
            c2965ay.c(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3);
        }
        Range range = (Range) this.e0.P;
        if (range != null) {
            c2965ay.c(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
        }
        ((InterfaceC7674sY2) this.V.S).r(c2965ay);
        if (!this.c0) {
            int i3 = this.d0;
            if (i3 == 0) {
                C1909Sj c1909Sj = this.f0;
                if (!c1909Sj.a && !c1909Sj.b) {
                    i2 = 2;
                }
            } else if (i3 != 1) {
            }
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            iArr = (int[]) this.R.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
            if (iArr != null) {
                i2 = 0;
            } else if (!i(i2, iArr)) {
                if (i(1, iArr)) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
            }
            c2965ay.c(key, Integer.valueOf(i2));
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_AWB_MODE;
            iArr2 = (int[]) this.R.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
            if (iArr2 != null || (!i(1, iArr2) && !i(1, iArr2))) {
                i = 0;
            }
            c2965ay.c(key2, Integer.valueOf(i));
            C9431z6 c9431z6 = this.X;
            c9431z6.getClass();
            CaptureRequest.Key key3 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
            c5062in = (C5062in) c9431z6.b;
            synchronized (c5062in.b) {
                int i4 = c5062in.a;
            }
            c2965ay.c(key3, Integer.valueOf(i4));
            c3500cyA = this.Z.a();
            for (C0358Dl c0358Dl : c3500cyA.f()) {
                c2965ay.b.n(c0358Dl, KQ.O, c3500cyA.h(c0358Dl));
            }
            C3500cy c3500cy = new C3500cy(C7239qv1.e(c2965ay.b), 14);
            C6236nA c6236nA = c5946m52.b;
            c6236nA.getClass();
            c6236nA.b = C2911ak1.i(c3500cy);
            objD = ((LQ) this.Z.a().P).d(C3500cy.b0, null);
            if (objD != null && (objD instanceof Integer)) {
                this.T.b.g.a.put("Camera2CameraControl", objD);
            }
            this.T.b.g.a.put("CameraControlSessionUpdateId", Long.valueOf(this.j0));
            return this.T.d();
        }
        c2965ay.c(CaptureRequest.FLASH_MODE, 2);
        i2 = 1;
        CaptureRequest.Key key4 = CaptureRequest.CONTROL_AE_MODE;
        iArr = (int[]) this.R.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr != null) {
            i2 = 0;
        } else if (!i(i2, iArr)) {
            if (i(1, iArr)) {
                i2 = 1;
            } else {
                i2 = 0;
            }
        }
        c2965ay.c(key4, Integer.valueOf(i2));
        CaptureRequest.Key key5 = CaptureRequest.CONTROL_AWB_MODE;
        iArr2 = (int[]) this.R.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr2 != null) {
            i = 0;
        } else {
            i = 0;
        }
        c2965ay.c(key5, Integer.valueOf(i));
        C9431z6 c9431z7 = this.X;
        c9431z7.getClass();
        CaptureRequest.Key key6 = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
        c5062in = (C5062in) c9431z7.b;
        synchronized (c5062in.b) {
            int i5 = c5062in.a;
            c2965ay.c(key6, Integer.valueOf(i5));
            c3500cyA = this.Z.a();
            while (r3.hasNext()) {
                c2965ay.b.n(c0358Dl, KQ.O, c3500cyA.h(c0358Dl));
            }
            C3500cy c3500cy2 = new C3500cy(C7239qv1.e(c2965ay.b), 14);
            C6236nA c6236nA2 = c5946m52.b;
            c6236nA2.getClass();
            c6236nA2.b = C2911ak1.i(c3500cy2);
            objD = ((LQ) this.Z.a().P).d(C3500cy.b0, null);
            if (objD != null) {
                this.T.b.g.a.put("Camera2CameraControl", objD);
            }
            this.T.b.g.a.put("CameraControlSessionUpdateId", Long.valueOf(this.j0));
            return this.T.d();
        }
    }

    public final int h(int i) {
        int[] iArr = (int[]) this.R.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (i(i, iArr)) {
            return i;
        }
        if (i(4, iArr)) {
            return 4;
        }
        return i(1, iArr) ? 1 : 0;
    }

    @Override // defpackage.InterfaceC0202By
    public final Rect j() {
        Rect rect = (Rect) this.R.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        return rect;
    }

    @Override // defpackage.InterfaceC0202By
    public final void k(int i) {
        int i2;
        synchronized (this.Q) {
            i2 = this.b0;
        }
        if (i2 > 0) {
            this.d0 = i;
            C7942tY2 c7942tY2 = this.Y;
            boolean z = true;
            if (this.d0 != 1 && this.d0 != 0) {
                z = false;
            }
            c7942tY2.d = z;
            this.h0 = Z03.h(Kf3.i(new O2(this, 3)));
        }
    }

    @Override // defpackage.InterfaceC0202By
    public final InterfaceFutureC7364rO0 m(final int i, final int i2, final ArrayList arrayList) {
        int i3;
        synchronized (this.Q) {
            i3 = this.b0;
        }
        if (i3 <= 0) {
            return new C0831Hz0(new C0098Ay("Camera is not active."), 1);
        }
        final int i4 = this.d0;
        C2010Ti0 c2010Ti0B = C2010Ti0.b(Z03.h(this.h0));
        InterfaceC1905Si interfaceC1905Si = new InterfaceC1905Si() { // from class: nx
            @Override // defpackage.InterfaceC1905Si
            /* JADX INFO: renamed from: apply */
            public final InterfaceFutureC7364rO0 mo2apply(Object obj) {
                C2277Vx c2277Vx = this.O.a0;
                C1909Sj c1909Sj = new C1909Sj(c2277Vx.d, 3);
                final C1757Qx c1757Qx = new C1757Qx(c2277Vx.g, c2277Vx.e, c2277Vx.a, c2277Vx.f, c1909Sj);
                ArrayList arrayList2 = c1757Qx.g;
                int i5 = i;
                C8316ux c8316ux = c2277Vx.a;
                if (i5 == 0) {
                    arrayList2.add(new C1134Kx(c8316ux));
                }
                boolean z = c2277Vx.c;
                final int i6 = i4;
                if (z) {
                    if (c2277Vx.b.a || c2277Vx.g == 3 || i2 == 1) {
                        arrayList2.add(new C2173Ux(c8316ux, i6, c2277Vx.e));
                    } else {
                        arrayList2.add(new C1030Jx(c8316ux, i6, c1909Sj));
                    }
                }
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0N = C0831Hz0.Q;
                boolean zIsEmpty = arrayList2.isEmpty();
                C1549Ox c1549Ox = c1757Qx.h;
                Executor executor = c1757Qx.b;
                if (!zIsEmpty) {
                    if (c1549Ox.a()) {
                        C1965Sx c1965Sx = new C1965Sx(0L, null);
                        c1757Qx.c.a(c1965Sx);
                        interfaceFutureC7364rO0N = c1965Sx.b;
                    }
                    C2010Ti0 c2010Ti0B2 = C2010Ti0.b(interfaceFutureC7364rO0N);
                    InterfaceC1905Si interfaceC1905Si2 = new InterfaceC1905Si() { // from class: Lx
                        @Override // defpackage.InterfaceC1905Si
                        /* JADX INFO: renamed from: apply */
                        public final InterfaceFutureC7364rO0 mo2apply(Object obj2) {
                            TotalCaptureResult totalCaptureResult = (TotalCaptureResult) obj2;
                            C1757Qx c1757Qx2 = c1757Qx;
                            c1757Qx2.getClass();
                            if (C2277Vx.b(i6, totalCaptureResult)) {
                                c1757Qx2.f = C1757Qx.j;
                            }
                            return c1757Qx2.h.b(totalCaptureResult);
                        }
                    };
                    c2010Ti0B2.getClass();
                    interfaceFutureC7364rO0N = Z03.n(Z03.n(c2010Ti0B2, interfaceC1905Si2, executor), new O2(c1757Qx, 7), executor);
                }
                C2010Ti0 c2010Ti0B3 = C2010Ti0.b(interfaceFutureC7364rO0N);
                C1341Mx c1341Mx = new C1341Mx(i6, c1757Qx, (ArrayList) arrayList);
                c2010Ti0B3.getClass();
                RunnableC6784pD runnableC6784pDN = Z03.n(c2010Ti0B3, c1341Mx, executor);
                Objects.requireNonNull(c1549Ox);
                runnableC6784pDN.a(new Z9(c1549Ox, 8), executor);
                return Z03.h(runnableC6784pDN);
            }
        };
        Executor executor = this.P;
        c2010Ti0B.getClass();
        return Z03.n(c2010Ti0B, interfaceC1905Si, executor);
    }

    @Override // defpackage.InterfaceC0202By
    public final void n(C5946m52 c5946m52) throws Exception {
        HashMap map;
        StreamConfigurationMap streamConfigurationMap;
        int[] validOutputFormatsForInput;
        C7942tY2 c7942tY2 = this.Y;
        C9124xy c9124xy = c7942tY2.a;
        while (true) {
            C8478vY2 c8478vY2 = c7942tY2.b;
            if (c8478vY2.c()) {
                break;
            } else {
                ((InterfaceC1446Nx0) c8478vY2.a()).close();
            }
        }
        C0935Iz0 c0935Iz0 = c7942tY2.i;
        StreamConfigurationMap streamConfigurationMap2 = null;
        if (c0935Iz0 != null) {
            C7937tX1 c7937tX1 = c7942tY2.g;
            if (c7937tX1 != null) {
                Z03.h(c0935Iz0.e).a(new RunnableC1963Sw1(c7937tX1, 26), AbstractC3162bg3.g());
                c7942tY2.g = null;
            }
            c0935Iz0.a();
            c7942tY2.i = null;
        }
        ImageWriter imageWriter = c7942tY2.j;
        if (imageWriter != null) {
            imageWriter.close();
            c7942tY2.j = null;
        }
        if (c7942tY2.c || c7942tY2.f) {
            return;
        }
        try {
            streamConfigurationMap2 = (StreamConfigurationMap) c9124xy.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        } catch (AssertionError e) {
            e.getMessage();
        }
        if (streamConfigurationMap2 == null || streamConfigurationMap2.getInputFormats() == null) {
            map = new HashMap();
        } else {
            map = new HashMap();
            for (int i : streamConfigurationMap2.getInputFormats()) {
                Size[] inputSizes = streamConfigurationMap2.getInputSizes(i);
                if (inputSizes != null) {
                    Arrays.sort(inputSizes, new C3611dN(true));
                    map.put(Integer.valueOf(i), inputSizes[0]);
                }
            }
        }
        if (!c7942tY2.e || map.isEmpty() || !map.containsKey(34) || (streamConfigurationMap = (StreamConfigurationMap) c9124xy.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) == null || (validOutputFormatsForInput = streamConfigurationMap.getValidOutputFormatsForInput(34)) == null) {
            return;
        }
        for (int i2 : validOutputFormatsForInput) {
            if (i2 == 256) {
                Size size = (Size) map.get(34);
                C2415Xf1 c2415Xf1 = new C2415Xf1(size.getWidth(), size.getHeight(), 34, 9);
                c7942tY2.h = c2415Xf1.P;
                c7942tY2.g = new C7937tX1(c2415Xf1);
                c2415Xf1.n(new C8019tp2(c7942tY2, 17), AbstractC3162bg3.e());
                C0935Iz0 c0935Iz1 = new C0935Iz0(c7942tY2.g.c(), new Size(c7942tY2.g.b(), c7942tY2.g.a()), 34);
                c7942tY2.i = c0935Iz1;
                C7937tX1 c7937tX2 = c7942tY2.g;
                InterfaceFutureC7364rO0 interfaceFutureC7364rO0H = Z03.h(c0935Iz1.e);
                Objects.requireNonNull(c7937tX2);
                interfaceFutureC7364rO0H.a(new RunnableC1963Sw1(c7937tX2, 26), AbstractC3162bg3.g());
                c5946m52.c(c7942tY2.i, W30.d);
                C2311Wf1 c2311Wf1 = c7942tY2.h;
                c5946m52.b.b(c2311Wf1);
                ArrayList arrayList = c5946m52.f;
                if (!arrayList.contains(c2311Wf1)) {
                    arrayList.add(c2311Wf1);
                }
                C8320uy c8320uy = new C8320uy(c7942tY2, 2);
                ArrayList arrayList2 = c5946m52.d;
                if (!arrayList2.contains(c8320uy)) {
                    arrayList2.add(c8320uy);
                }
                c5946m52.g = new InputConfiguration(c7942tY2.g.b(), c7942tY2.g.a(), c7942tY2.g.k());
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [tx, vf0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void o(boolean z) {
        C1813Rl c1813Rl;
        final C8777wf0 c8777wf0 = this.U;
        if (z != c8777wf0.b) {
            c8777wf0.b = z;
            if (!c8777wf0.b) {
                C8509vf0 c8509vf0 = c8777wf0.d;
                C8316ux c8316ux = c8777wf0.a;
                ((HashSet) c8316ux.O.b).remove(c8509vf0);
                C3229bx c3229bx = c8777wf0.h;
                if (c3229bx != null) {
                    c3229bx.c(new C0098Ay("Cancelled by another cancelFocusAndMetering()"));
                    c8777wf0.h = null;
                }
                ((HashSet) c8316ux.O.b).remove(null);
                c8777wf0.h = null;
                if (c8777wf0.e.length > 0) {
                    c8777wf0.a(true, false);
                }
                MeteringRectangle[] meteringRectangleArr = C8777wf0.i;
                c8777wf0.e = meteringRectangleArr;
                c8777wf0.f = meteringRectangleArr;
                c8777wf0.g = meteringRectangleArr;
                final long jQ = c8316ux.q();
                if (c8777wf0.h != null) {
                    final int iH = c8316ux.h(c8777wf0.c != 3 ? 4 : 3);
                    ?? r7 = new InterfaceC8048tx() { // from class: vf0
                        @Override // defpackage.InterfaceC8048tx
                        public final boolean i(TotalCaptureResult totalCaptureResult) {
                            C8777wf0 c8777wf1 = c8777wf0;
                            c8777wf1.getClass();
                            if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != iH || !C8316ux.l(totalCaptureResult, jQ)) {
                                return false;
                            }
                            C3229bx c3229bx2 = c8777wf1.h;
                            if (c3229bx2 != null) {
                                c3229bx2.b(null);
                                c8777wf1.h = null;
                            }
                            return true;
                        }
                    };
                    c8777wf0.d = r7;
                    c8316ux.a(r7);
                }
            }
        }
        QJ qj = this.V;
        if (qj.O != z) {
            qj.O = z;
            if (!z) {
                synchronized (((C3981ek1) qj.Q)) {
                    ((C3981ek1) qj.Q).g();
                    C3981ek1 c3981ek1 = (C3981ek1) qj.Q;
                    c1813Rl = new C1813Rl(c3981ek1.d(), c3981ek1.b(), c3981ek1.c(), c3981ek1.a());
                }
                Looper looperMyLooper = Looper.myLooper();
                Looper mainLooper = Looper.getMainLooper();
                C1807Rj1 c1807Rj1 = (C1807Rj1) qj.R;
                if (looperMyLooper == mainLooper) {
                    c1807Rj1.h(c1813Rl);
                } else {
                    c1807Rj1.i(c1813Rl);
                }
                ((InterfaceC7674sY2) qj.S).y();
                ((C8316ux) qj.P).q();
            }
        }
        U70 u70 = this.W;
        if (u70.b != z) {
            u70.b = z;
            if (!z) {
                if (u70.c) {
                    u70.c = false;
                    ((C8316ux) u70.d).d(false);
                    C1807Rj1 c1807Rj2 = (C1807Rj1) u70.e;
                    if (AbstractC3672db3.g()) {
                        c1807Rj2.h(0);
                    } else {
                        c1807Rj2.i(0);
                    }
                }
                C3229bx c3229bx2 = (C3229bx) u70.f;
                if (c3229bx2 != null) {
                    c3229bx2.c(new C0098Ay("Camera is not active."));
                    u70.f = null;
                }
            }
        }
        C9431z6 c9431z6 = this.X;
        if (z != c9431z6.a) {
            c9431z6.a = z;
            if (!z) {
                C5062in c5062in = (C5062in) c9431z6.b;
                synchronized (c5062in.b) {
                    c5062in.a = 0;
                }
            }
        }
        C6173mx c6173mx = this.Z;
        c6173mx.getClass();
        c6173mx.d.execute(new RunnableC9600zj(c6173mx, z, 2));
    }

    public final void p(List list) {
        InterfaceC5909ly interfaceC5909ly;
        LS1 ls1 = this.S;
        ls1.getClass();
        list.getClass();
        C0406Dx c0406Dx = (C0406Dx) ls1.O;
        c0406Dx.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C6504oA c6504oA = (C6504oA) it.next();
            HashSet hashSet = new HashSet();
            C2911ak1.g();
            Range range = C8540vm.e;
            ArrayList arrayList2 = new ArrayList();
            C6927pk1.a();
            hashSet.addAll(c6504oA.a);
            C2911ak1 c2911ak1I = C2911ak1.i(c6504oA.b);
            arrayList2.addAll(c6504oA.e);
            ArrayMap arrayMap = new ArrayMap();
            C2464Xr2 c2464Xr2 = c6504oA.g;
            for (String str : c2464Xr2.a.keySet()) {
                arrayMap.put(str, c2464Xr2.a.get(str));
            }
            C6927pk1 c6927pk1 = new C6927pk1(arrayMap);
            InterfaceC5909ly interfaceC5909ly2 = (c6504oA.c != 5 || (interfaceC5909ly = c6504oA.h) == null) ? null : interfaceC5909ly;
            if (Collections.unmodifiableList(c6504oA.a).isEmpty() && c6504oA.f) {
                if (hashSet.isEmpty()) {
                    C5050ik c5050ik = c0406Dx.O;
                    c5050ik.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry entry : c5050ik.a.entrySet()) {
                        OI2 oi2 = (OI2) entry.getValue();
                        if (oi2.d && oi2.c) {
                            arrayList3.add(((OI2) entry.getValue()).a);
                        }
                    }
                    Iterator it2 = Collections.unmodifiableCollection(arrayList3).iterator();
                    while (it2.hasNext()) {
                        List listUnmodifiableList = Collections.unmodifiableList(((C6750p52) it2.next()).f.a);
                        if (!listUnmodifiableList.isEmpty()) {
                            Iterator it3 = listUnmodifiableList.iterator();
                            while (it3.hasNext()) {
                                hashSet.add((SX) it3.next());
                            }
                        }
                    }
                    if (hashSet.isEmpty()) {
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(hashSet);
            C7239qv1 c7239qv1E = C7239qv1.e(c2911ak1I);
            ArrayList arrayList5 = new ArrayList(arrayList2);
            C2464Xr2 c2464Xr3 = C2464Xr2.b;
            ArrayMap arrayMap2 = new ArrayMap();
            Map map = c6927pk1.a;
            for (String str2 : map.keySet()) {
                arrayMap2.put(str2, map.get(str2));
            }
            arrayList.add(new C6504oA(arrayList4, c7239qv1E, c6504oA.c, c6504oA.d, arrayList5, c6504oA.f, new C2464Xr2(arrayMap2), interfaceC5909ly2));
        }
        c0406Dx.toString();
        c0406Dx.Y.f(arrayList);
    }

    public final long q() {
        this.j0 = this.g0.getAndIncrement();
        ((C0406Dx) this.S.O).I();
        return this.j0;
    }
}
