package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.Size;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.security.crypto.MasterKey;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: om0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C6666om0 implements InterfaceC9046xf1, InterfaceC9312yf, InterfaceC9392yy, InterfaceC1906Si0, InterfaceC7674sY2, InterfaceC0272Cp1, InterfaceC1905Si, QF0, InterfaceC3496cx {
    public static volatile C6666om0 Q;
    public static volatile C6666om0 S;
    public final /* synthetic */ int O;
    public Object P;
    public static final Object R = new Object();
    public static final C0667Gk0 T = new C0667Gk0(1);
    public static final C7057qE0 U = new C7057qE0(18);

    public /* synthetic */ C6666om0(int i, boolean z) {
        this.O = i;
    }

    public static C6666om0 G() {
        if (S == null) {
            synchronized (R) {
                try {
                    if (S == null) {
                        S = new C6666om0(1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C6666om0 c6666om0 = S;
        Je3.h(c6666om0);
        return c6666om0;
    }

    public static C3987em I(C1605Pl c1605Pl) throws C0195Bw0 {
        C3987em c3987em = c1605Pl.a;
        InterfaceC1446Nx0 interfaceC1446Nx0 = (InterfaceC1446Nx0) c3987em.a;
        Rect rect = c3987em.e;
        try {
            byte[] bArrD = AbstractC5565kf3.d(interfaceC1446Nx0, rect, c1605Pl.b, c3987em.f);
            try {
                C5423k80 c5423k80 = new C5423k80(new C8370v80(new ByteArrayInputStream(bArrD)));
                Size size = new Size(rect.width(), rect.height());
                Rect rect2 = new Rect(0, 0, rect.width(), rect.height());
                RectF rectF = CE2.a;
                Matrix matrix = new Matrix(c3987em.g);
                matrix.postTranslate(-rect.left, -rect.top);
                return new C3987em(bArrD, c5423k80, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, size, rect2, c3987em.f, matrix, c3987em.h);
            } catch (IOException e) {
                throw new C0195Bw0(0, "Failed to extract Exif from YUV-generated JPEG", e);
            }
        } catch (C5914lz0 e2) {
            throw new C0195Bw0(1, "Failed to encode the image to JPEG.", e2);
        }
    }

    @Override // defpackage.InterfaceC0272Cp1
    public void A(Object obj) {
        if (((InterfaceC6289nN0) obj) != null) {
            PZ pz = (PZ) this.P;
            if (pz.T) {
                pz.j();
                throw null;
            }
        }
    }

    @Override // defpackage.QF0
    public int B(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
            long jA = Fg3.a(keyEvent.getKeyCode());
            if (C3580dF0.a(jA, OU0.i)) {
                i = 35;
            } else if (C3580dF0.a(jA, OU0.j)) {
                i = 36;
            } else if (C3580dF0.a(jA, OU0.k)) {
                i = 38;
            } else if (C3580dF0.a(jA, OU0.l)) {
                i = 37;
            }
        } else if (keyEvent.isCtrlPressed()) {
            long jA2 = Fg3.a(keyEvent.getKeyCode());
            if (C3580dF0.a(jA2, OU0.i)) {
                i = 4;
            } else if (C3580dF0.a(jA2, OU0.j)) {
                i = 3;
            } else if (C3580dF0.a(jA2, OU0.k)) {
                i = 6;
            } else if (C3580dF0.a(jA2, OU0.l)) {
                i = 5;
            } else if (C3580dF0.a(jA2, OU0.c)) {
                i = 20;
            } else if (C3580dF0.a(jA2, OU0.t)) {
                i = 23;
            } else if (C3580dF0.a(jA2, OU0.s)) {
                i = 22;
            } else if (C3580dF0.a(jA2, OU0.h)) {
                i = 43;
            }
        } else if (keyEvent.isShiftPressed()) {
            long jA3 = Fg3.a(keyEvent.getKeyCode());
            if (C3580dF0.a(jA3, OU0.o)) {
                i = 41;
            } else if (C3580dF0.a(jA3, OU0.p)) {
                i = 42;
            }
        } else if (keyEvent.isAltPressed()) {
            long jA4 = Fg3.a(keyEvent.getKeyCode());
            if (C3580dF0.a(jA4, OU0.s)) {
                i = 24;
            } else if (C3580dF0.a(jA4, OU0.t)) {
                i = 25;
            }
        }
        return i == 0 ? ((QF0) this.P).B(keyEvent) : i;
    }

    public Object C(Object obj) throws Exception {
        C3987em c3987emI;
        C1605Pl c1605Pl = (C1605Pl) obj;
        C3987em c3987em = c1605Pl.a;
        try {
            int i = c3987em.c;
            Object obj2 = c3987em.a;
            if (i == 35) {
                c3987emI = I(c1605Pl);
            } else {
                if (i != 256) {
                    throw new IllegalArgumentException("Unexpected format: " + i);
                }
                c3987emI = H(c1605Pl);
            }
            ((InterfaceC1446Nx0) obj2).close();
            return c3987emI;
        } catch (Throwable th) {
            ((InterfaceC1446Nx0) c3987em.a).close();
            throw th;
        }
    }

    public float D(int i) {
        Object obj;
        C9224yK0 c9224yK0 = (C9224yK0) this.P;
        C7348rK0 c7348rK0H = c9224yK0.h();
        if (c7348rK0H.j.isEmpty()) {
            return 0.0f;
        }
        List list = c7348rK0H.j;
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i2);
            if (((C7616sK0) obj).a == i) {
                break;
            }
            i2++;
        }
        C7616sK0 c7616sK0 = (C7616sK0) obj;
        if (c7616sK0 != null) {
            return c7616sK0.m;
        }
        int size2 = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size2; i4++) {
            i3 += ((C7616sK0) list.get(i4)).n;
        }
        return ((i - E()) * ((i3 / list.size()) + c7348rK0H.p)) - c9224yK0.d.b();
    }

    public int E() {
        return ((C9224yK0) this.P).d.a();
    }

    public InterfaceC2232Vl2 F() {
        C6748p50 c6748p50A = C6748p50.a();
        if (c6748p50A.b() == 1) {
            return new C1039Jz0(true);
        }
        C9126xy1 c9126xy1H = T03.h(Boolean.FALSE, H53.Y);
        c6748p50A.h(new C7667sX(c9126xy1H, this));
        return c9126xy1H;
    }

    public C3987em H(C1605Pl c1605Pl) {
        byte[] bArrCopyOfRange;
        byte b;
        C3987em c3987em = c1605Pl.a;
        InterfaceC1446Nx0 interfaceC1446Nx0 = (InterfaceC1446Nx0) c3987em.a;
        int i = 0;
        if (((C1974Sz0) ((C6666om0) this.P).P) == null) {
            ByteBuffer byteBufferA = interfaceC1446Nx0.k()[0].A();
            bArrCopyOfRange = new byte[byteBufferA.capacity()];
            byteBufferA.rewind();
            byteBufferA.get(bArrCopyOfRange);
        } else {
            ByteBuffer byteBufferA2 = interfaceC1446Nx0.k()[0].A();
            int iCapacity = byteBufferA2.capacity();
            byte[] bArr = new byte[iCapacity];
            byteBufferA2.rewind();
            byteBufferA2.get(bArr);
            int i2 = 2;
            int i3 = 2;
            while (true) {
                if (i3 + 4 > iCapacity || (b = bArr[i3]) != -1) {
                    while (true) {
                        int i4 = i2 + 1;
                        if (i4 <= iCapacity) {
                            if (bArr[i2] == -1 && bArr[i4] == -40) {
                                i = i2;
                                break;
                            }
                            i2 = i4;
                        } else {
                            i = -1;
                            break;
                        }
                    }
                    if (i == -1) {
                        bArrCopyOfRange = bArr;
                    }
                } else if (b != -1 || bArr[i3 + 1] != -38) {
                    i3 += (((bArr[i3 + 2] & 255) << 8) | (bArr[i3 + 3] & 255)) + 2;
                }
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i, byteBufferA2.limit());
            }
        }
        byte[] bArr2 = bArrCopyOfRange;
        C5423k80 c5423k80 = c3987em.b;
        Objects.requireNonNull(c5423k80);
        return new C3987em(bArr2, c5423k80, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, c3987em.d, c3987em.e, c3987em.f, c3987em.g, c3987em.h);
    }

    public void J(HashMap map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            HashMap map2 = (HashMap) this.P;
            if (value == null) {
                map2.put(str, null);
            } else {
                Class<?> cls = value.getClass();
                if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                    map2.put(str, value);
                } else {
                    int i = 0;
                    if (cls == boolean[].class) {
                        boolean[] zArr = (boolean[]) value;
                        C4182fW c4182fW = C4182fW.b;
                        Boolean[] boolArr = new Boolean[zArr.length];
                        while (i < zArr.length) {
                            boolArr[i] = Boolean.valueOf(zArr[i]);
                            i++;
                        }
                        map2.put(str, boolArr);
                    } else if (cls == byte[].class) {
                        byte[] bArr = (byte[]) value;
                        C4182fW c4182fW2 = C4182fW.b;
                        Byte[] bArr2 = new Byte[bArr.length];
                        while (i < bArr.length) {
                            bArr2[i] = Byte.valueOf(bArr[i]);
                            i++;
                        }
                        map2.put(str, bArr2);
                    } else if (cls == int[].class) {
                        int[] iArr = (int[]) value;
                        C4182fW c4182fW3 = C4182fW.b;
                        Integer[] numArr = new Integer[iArr.length];
                        while (i < iArr.length) {
                            numArr[i] = Integer.valueOf(iArr[i]);
                            i++;
                        }
                        map2.put(str, numArr);
                    } else if (cls == long[].class) {
                        long[] jArr = (long[]) value;
                        C4182fW c4182fW4 = C4182fW.b;
                        Long[] lArr = new Long[jArr.length];
                        while (i < jArr.length) {
                            lArr[i] = Long.valueOf(jArr[i]);
                            i++;
                        }
                        map2.put(str, lArr);
                    } else if (cls == float[].class) {
                        float[] fArr = (float[]) value;
                        C4182fW c4182fW5 = C4182fW.b;
                        Float[] fArr2 = new Float[fArr.length];
                        while (i < fArr.length) {
                            fArr2[i] = Float.valueOf(fArr[i]);
                            i++;
                        }
                        map2.put(str, fArr2);
                    } else {
                        if (cls != double[].class) {
                            throw new IllegalArgumentException("Key " + str + " has invalid type " + cls);
                        }
                        double[] dArr = (double[]) value;
                        C4182fW c4182fW6 = C4182fW.b;
                        Double[] dArr2 = new Double[dArr.length];
                        while (i < dArr.length) {
                            dArr2[i] = Double.valueOf(dArr[i]);
                            i++;
                        }
                        map2.put(str, dArr2);
                    }
                }
            }
        }
    }

    public void K(Context context, ServiceConnection serviceConnection) {
        if (!(serviceConnection instanceof Le3)) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.P;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    try {
                        context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                    } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                    }
                    return;
                } finally {
                    concurrentHashMap.remove(serviceConnection);
                }
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    public void L(int i, boolean z) {
        ((C5748lM) this.P).M(i, z);
    }

    public void M(int i, C1745Qu c1745Qu) {
        ((C5748lM) this.P).O(i, c1745Qu);
    }

    public void N(int i, double d) {
        C5748lM c5748lM = (C5748lM) this.P;
        c5748lM.getClass();
        c5748lM.S(i, Double.doubleToRawLongBits(d));
    }

    public void O(int i, int i2) {
        ((C5748lM) this.P).U(i, i2);
    }

    public void P(int i, int i2) {
        ((C5748lM) this.P).Q(i, i2);
    }

    public void Q(int i, long j) {
        ((C5748lM) this.P).S(i, j);
    }

    public void R(int i, float f) {
        C5748lM c5748lM = (C5748lM) this.P;
        c5748lM.getClass();
        c5748lM.Q(i, Float.floatToRawIntBits(f));
    }

    public void S(int i, Object obj, GZ1 gz1) {
        C5748lM c5748lM = (C5748lM) this.P;
        c5748lM.a0(i, 3);
        gz1.b((AbstractC4580h0) obj, c5748lM.a);
        c5748lM.a0(i, 4);
    }

    public void T(int i, int i2) {
        ((C5748lM) this.P).U(i, i2);
    }

    public void U(int i, long j) {
        ((C5748lM) this.P).d0(i, j);
    }

    public void V(int i, Object obj, GZ1 gz1) {
        ((C5748lM) this.P).W(i, (AbstractC4580h0) obj, gz1);
    }

    public void W(int i, int i2) {
        ((C5748lM) this.P).Q(i, i2);
    }

    public void X(int i, long j) {
        ((C5748lM) this.P).S(i, j);
    }

    public void Y(int i, int i2) {
        ((C5748lM) this.P).b0(i, (i2 >> 31) ^ (i2 << 1));
    }

    public void Z(int i, long j) {
        ((C5748lM) this.P).d0(i, (j >> 63) ^ (j << 1));
    }

    public void a0(int i, int i2) {
        ((C5748lM) this.P).b0(i, i2);
    }

    @Override // defpackage.InterfaceC1905Si
    /* JADX INFO: renamed from: apply */
    public InterfaceFutureC7364rO0 mo2apply(Object obj) {
        return Z03.f(((InterfaceC1075Ki0) this.P).apply(obj));
    }

    public void b0(int i, long j) {
        ((C5748lM) this.P).d0(i, j);
    }

    @Override // defpackage.WN1
    public LQ c() {
        return C7239qv1.Q;
    }

    public boolean c0(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((PW2.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof Le3) {
            if (executor == null) {
                executor = null;
            }
            return (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i) : context.bindService(intent, i, executor, serviceConnection);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.P;
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction());
        }
        if (executor == null) {
            executor = null;
        }
        try {
            boolean zBindService = (Build.VERSION.SDK_INT < 29 || executor == null) ? context.bindService(intent, serviceConnection, i) : context.bindService(intent, i, executor, serviceConnection);
            if (zBindService) {
                return zBindService;
            }
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            return false;
        } catch (Throwable th) {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            throw th;
        }
    }

    @Override // defpackage.InterfaceC1906Si0
    public void e(Object obj) {
        switch (this.O) {
            case 12:
                return;
            case 20:
                JA0 ja0 = (JA0) obj;
                C8360v60 c8360v60 = (C8360v60) this.P;
                c8360v60.p.getClass();
                long jR = C6718oz0.r();
                if (ja0.f.get()) {
                    throw new IllegalStateException("The buffer is submitted or canceled.");
                }
                Re3.c(jR >= 0);
                ja0.g = jR;
                if (ja0.f.get()) {
                    throw new IllegalStateException("The buffer is submitted or canceled.");
                }
                ja0.h = true;
                ja0.b();
                Z03.a(Z03.h(ja0.d), new LW1(this, 22), c8360v60.h);
                return;
            default:
                return;
        }
    }

    @Override // defpackage.InterfaceC9046xf1
    public void g(MenuC3957ef1 menuC3957ef1, boolean z) {
        if (menuC3957ef1 instanceof SubMenuC3463co2) {
            ((SubMenuC3463co2) menuC3957ef1).v.j().c(false);
        }
        InterfaceC9046xf1 interfaceC9046xf1 = ((C8339v2) this.P).S;
        if (interfaceC9046xf1 != null) {
            interfaceC9046xf1.g(menuC3957ef1, z);
        }
    }

    @Override // defpackage.InterfaceC7674sY2
    public void i(TotalCaptureResult totalCaptureResult) {
    }

    @Override // defpackage.InterfaceC9312yf
    public void n(int i) {
    }

    @Override // defpackage.InterfaceC1906Si0
    public void p(Throwable th) throws Exception {
        switch (this.O) {
            case 12:
                synchronized (((C9183yA) this.P).a) {
                    try {
                        ((C2668Zq2) ((C9183yA) this.P).e.P).p();
                        int iC = AbstractC0094Ax.C(((C9183yA) this.P).l);
                        if ((iC == 3 || iC == 5 || iC == 6) && !(th instanceof CancellationException)) {
                            C9183yA c9183yA = (C9183yA) this.P;
                            int i = c9183yA.l;
                            c9183yA.b();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 20:
                ((C8360v60) this.P).b(0, "Unable to acquire InputBuffer.", th);
                return;
            default:
                ((C8045tw0) this.P).close();
                return;
        }
    }

    @Override // defpackage.InterfaceC7674sY2
    public float q() {
        Float f = (Float) ((C9124xy) this.P).a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f != null && f.floatValue() >= 1.0f) {
            return f.floatValue();
        }
        return 1.0f;
    }

    @Override // defpackage.InterfaceC7674sY2
    public void r(C2965ay c2965ay) {
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        C4419gO0 c4419gO0 = (C4419gO0) this.P;
        Re3.f("The result can only set once!", c4419gO0.T == null);
        c4419gO0.T = c3229bx;
        return "ListFuture[" + this + "]";
    }

    @Override // defpackage.InterfaceC9312yf
    public void u(int i) {
    }

    @Override // defpackage.InterfaceC7674sY2
    public float w() {
        return 1.0f;
    }

    @Override // defpackage.InterfaceC7674sY2
    public void y() {
    }

    @Override // defpackage.InterfaceC9046xf1
    public boolean z(MenuC3957ef1 menuC3957ef1) {
        C8339v2 c8339v2 = (C8339v2) this.P;
        if (menuC3957ef1 == c8339v2.Q) {
            return false;
        }
        ((SubMenuC3463co2) menuC3957ef1).w.getClass();
        c8339v2.getClass();
        InterfaceC9046xf1 interfaceC9046xf1 = c8339v2.S;
        if (interfaceC9046xf1 != null) {
            return interfaceC9046xf1.z(menuC3957ef1);
        }
        return false;
    }

    public /* synthetic */ C6666om0(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    public C6666om0(int i) {
        InterfaceC0752Hf1 interfaceC0752Hf1;
        this.O = i;
        switch (i) {
            case 1:
                this.P = new ConcurrentHashMap();
                break;
            case 2:
                try {
                    interfaceC0752Hf1 = (InterfaceC0752Hf1) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    interfaceC0752Hf1 = T;
                }
                InterfaceC0752Hf1[] interfaceC0752Hf1Arr = {C0667Gk0.b, interfaceC0752Hf1};
                CU0 cu0 = new CU0();
                cu0.a = interfaceC0752Hf1Arr;
                Charset charset = AbstractC7049qC0.a;
                this.P = cu0;
                break;
            case 3:
                C7554s53 c7554s53 = C7554s53.c;
                RF0 rf0 = new RF0(new V43[]{C8289uq0.q0, U}, 23);
                Charset charset2 = AbstractC5674l43.a;
                this.P = rf0;
                break;
            case 7:
                this.P = new AtomicBoolean(false);
                break;
            case 10:
                this.P = new C1501Ol(new Object());
                break;
            case 11:
                this.P = new AtomicInteger(0);
                break;
            case TYPE_SFIXED32_VALUE:
                this.P = new HashMap();
                break;
            default:
                this.P = new HashSet();
                break;
        }
    }

    public C6666om0(KA ka, int i) {
        this.O = i;
        switch (i) {
            case 23:
                this.P = new C6666om0(ka, 26);
                break;
            case 26:
                this.P = (C1974Sz0) ka.d(C1974Sz0.class);
                break;
            default:
                C4069f5 c4069f5 = (C4069f5) ka.d(C4069f5.class);
                if (c4069f5 == null) {
                    this.P = null;
                } else {
                    this.P = c4069f5.a;
                }
                break;
        }
    }

    public C6666om0(C5748lM c5748lM) {
        this.O = 13;
        AbstractC7049qC0.a(c5748lM, "output");
        this.P = c5748lM;
        c5748lM.a = this;
    }

    public C6666om0(TextView textView) {
        this.O = 19;
        Re3.e(textView, "textView cannot be null");
        this.P = new G50(textView);
    }
}
