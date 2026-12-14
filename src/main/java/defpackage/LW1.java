package defpackage;

import android.content.Context;
import android.media.Image;
import android.net.Uri;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.Base64;
import android.util.Range;
import android.util.SparseArray;
import android.widget.EditText;
import com.google.android.gms.common.internal.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class LW1 implements InterfaceC8015to2, InterfaceC5605kp, InterfaceC1906Si0, InterfaceC9385yw0, WN1, InterfaceC5028if1, KM1, InterfaceC3496cx {
    public static LW1 Q;
    public static final MW1 R = new MW1(0, false, false, 0, 0);
    public static final LW1 S = new LW1(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, 1);
    public static final Object T = new Object();
    public static LW1 U;
    public final /* synthetic */ int O;
    public Object P;

    public /* synthetic */ LW1(int i, boolean z) {
        this.O = i;
    }

    public static synchronized LW1 B() {
        try {
            if (Q == null) {
                Q = new LW1(0, false);
            }
        } catch (Throwable th) {
            throw th;
        }
        return Q;
    }

    public static LW1 C() {
        LW1 lw1;
        synchronized (T) {
            try {
                if (U == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    U = new LW1(handlerThread.getLooper());
                }
                lw1 = U;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lw1;
    }

    public static C8795wi3 K(Callable callable) {
        C2272Vv2 c2272Vv2 = new C2272Vv2();
        X63.O.execute(new RunnableC2218Vi0(21, callable, c2272Vv2));
        return c2272Vv2.a;
    }

    public static SV2 y(LW1 lw1, SV2 sv2, long j, int i, int i2, int i3, List list, int i4) {
        long j2 = (i4 & 2) != 0 ? sv2.b : j;
        int i5 = (i4 & 4) != 0 ? sv2.c : i;
        int i6 = (i4 & 8) != 0 ? sv2.d : i2;
        int i7 = (i4 & 16) != 0 ? sv2.f : i3;
        List list2 = (i4 & 32) != 0 ? sv2.g : list;
        lw1.getClass();
        return new SV2(sv2.a, j2, i5, i6, sv2.e, i7, list2);
    }

    public ByteBuffer A() {
        return ((Image.Plane) this.P).getBuffer();
    }

    public KeyListener D(KeyListener keyListener) {
        if (!(!(keyListener instanceof NumberKeyListener))) {
            return keyListener;
        }
        ((RA0) ((LS1) this.P).O).getClass();
        if (keyListener instanceof C9427z50) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C9427z50(keyListener);
    }

    public int E() {
        return ((Image.Plane) this.P).getPixelStride();
    }

    public int F() {
        return ((Image.Plane) this.P).getRowStride();
    }

    public void G(float f, float f2, float f3, float f4) {
        C7398rW2 c7398rW2 = (C7398rW2) this.P;
        InterfaceC3024bA interfaceC3024bAT = c7398rW2.t();
        long jA = AbstractC4986iW.a(C2088Ub2.d(c7398rW2.C()) - (f3 + f), C2088Ub2.b(c7398rW2.C()) - (f4 + f2));
        if (C2088Ub2.d(jA) < 0.0f || C2088Ub2.b(jA) < 0.0f) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
        }
        c7398rW2.W(jA);
        interfaceC3024bAT.f(f, f2);
    }

    public C7416rb H(String str, String str2) {
        SV2 sv2 = (SV2) this.P;
        long j = sv2.b;
        Q50 q50 = Q50.O;
        int i = sv2.c;
        this.P = new SV2(false, j, i, 0, Float.NaN, 0, q50);
        return new C7416rb(str, AbstractC6494o8.k(str2, i, " entries="), false);
    }

    public void I(float f, long j) {
        InterfaceC3024bA interfaceC3024bAT = ((C7398rW2) this.P).t();
        interfaceC3024bAT.f(C1935Sp1.e(j), C1935Sp1.f(j));
        interfaceC3024bAT.b(f);
        interfaceC3024bAT.f(-C1935Sp1.e(j), -C1935Sp1.f(j));
    }

    public void J(float f, float f2, long j) {
        InterfaceC3024bA interfaceC3024bAT = ((C7398rW2) this.P).t();
        interfaceC3024bAT.f(C1935Sp1.e(j), C1935Sp1.f(j));
        interfaceC3024bAT.a(f, f2);
        interfaceC3024bAT.f(-C1935Sp1.e(j), -C1935Sp1.f(j));
    }

    public void L(boolean z) {
        I50 i50 = (I50) ((RA0) ((LS1) this.P).O).Q;
        if (i50.R != z) {
            if (i50.Q != null) {
                C6748p50 c6748p50A = C6748p50.a();
                H50 h50 = i50.Q;
                c6748p50A.getClass();
                Re3.e(h50, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = c6748p50A.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    c6748p50A.b.remove(h50);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            i50.R = z;
            if (z) {
                I50.a(i50.O, C6748p50.a().b());
            }
        }
    }

    public void M(float f, float f2) {
        ((C7398rW2) this.P).t().f(f, f2);
    }

    @Override // defpackage.WN1
    public LQ c() {
        return (LQ) this.P;
    }

    @Override // defpackage.InterfaceC1906Si0
    public void e(Object obj) {
        switch (this.O) {
            case 9:
                C0406Dx c0406Dx = (C0406Dx) this.P;
                if (c0406Dx.b0.a == 2 && c0406Dx.n0 == 4) {
                    ((C0406Dx) this.P).C(5);
                    break;
                }
                break;
            case 22:
                break;
            default:
                break;
        }
    }

    @Override // defpackage.InterfaceC9385yw0
    public void g(C0195Bw0 c0195Bw0) {
        ((InterfaceC2077Tz) this.P).l(new C1761Qy(AbstractC1329Mu.h("Photo fail: ", c0195Bw0.getMessage()), null, false));
    }

    @Override // defpackage.InterfaceC8015to2, defpackage.KM1
    public Object get() {
        switch (this.O) {
            case 7:
                C7464rl c7464rl = (C7464rl) this.P;
                int i = c7464rl.c;
                if (i == -1) {
                    i = 5;
                }
                int i2 = c7464rl.b;
                if (i2 == -1) {
                    i2 = 2;
                }
                int i3 = c7464rl.e;
                if (i3 == -1) {
                    i3 = 1;
                }
                Range range = C7464rl.g;
                Range range2 = c7464rl.d;
                int iD = range.equals(range2) ? 44100 : Wb3.d(range2, i3, i2, ((Integer) range2.getUpper()).intValue());
                List list = C7197ql.e;
                C6956pr2 c6956pr2 = new C6956pr2(3);
                c6956pr2.P = -1;
                c6956pr2.Q = -1;
                c6956pr2.R = -1;
                c6956pr2.S = -1;
                c6956pr2.P = Integer.valueOf(i);
                c6956pr2.S = Integer.valueOf(i2);
                c6956pr2.R = Integer.valueOf(i3);
                c6956pr2.Q = Integer.valueOf(iD);
                return c6956pr2.c();
            default:
                String packageName = ((Context) ((KM1) this.P).get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    @Override // defpackage.InterfaceC5605kp
    public void i(VQ vq) {
        boolean z = vq.P == 0;
        a aVar = (a) this.P;
        if (z) {
            aVar.m(null, aVar.w);
            return;
        }
        RF0 rf0 = aVar.o;
        if (rf0 != null) {
            ((InterfaceC0363Dm0) rf0.P).b(vq);
        }
    }

    @Override // defpackage.InterfaceC9385yw0
    public void n(C6666om0 c6666om0) {
        Uri uri = (Uri) c6666om0.P;
        ((InterfaceC2077Tz) this.P).l(new C1761Qy("Photo save · Pictures/Maya", uri != null ? uri.toString() : null, true));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v5 p52, still in use, count: 2, list:
          (r1v5 p52) from 0x0056: INVOKE (r1v5 p52) VIRTUAL call: p52.b():java.util.List A[MD:():java.util.List (m), WRAPPED]
          (r1v5 p52) from 0x0062: PHI (r1 I:??) = (r1v2 p52), (r1v5 p52) binds: [B:19:0x0061, B:37:0x0062] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.InterfaceC1906Si0
    public void p(java.lang.Throwable r5) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.LW1.p(java.lang.Throwable):void");
    }

    @Override // defpackage.InterfaceC5028if1
    public void q(MenuC3957ef1 menuC3957ef1, MenuItemC5295jf1 menuItemC5295jf1) {
        ((WC) this.P).U.removeCallbacksAndMessages(menuC3957ef1);
    }

    @Override // defpackage.InterfaceC5028if1
    public void r(MenuC3957ef1 menuC3957ef1, MenuItemC5295jf1 menuItemC5295jf1) {
        WC wc = (WC) this.P;
        wc.U.removeCallbacksAndMessages(null);
        ArrayList arrayList = wc.W;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (menuC3957ef1 == ((VC) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        wc.U.postAtTime(new UC(this, i2 < arrayList.size() ? (VC) arrayList.get(i2) : null, menuItemC5295jf1, menuC3957ef1), menuC3957ef1, SystemClock.uptimeMillis() + 200);
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        C2010Ti0 c2010Ti0 = (C2010Ti0) this.P;
        Re3.f("The result can only set once!", c2010Ti0.P == null);
        c2010Ti0.P = c3229bx;
        return "FutureChain[" + c2010Ti0 + "]";
    }

    public String toString() {
        switch (this.O) {
            case 1:
                return "Bradford";
            default:
                return super.toString();
        }
    }

    public C3379cW u() {
        Context context = (Context) this.P;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        C3379cW c3379cW = new C3379cW();
        c3379cW.O = C9139y10.a(S03.a);
        C2711a1 c2711a1 = new C2711a1(context);
        c3379cW.P = c2711a1;
        c3379cW.Q = C9139y10.a(new YJ1(12, c2711a1, new C7124qV(c2711a1, 0)));
        C2711a1 c2711a2 = c3379cW.P;
        c3379cW.R = new C7124qV(c2711a2, 1);
        KM1 km1A = C9139y10.a(new CX(c3379cW.R, C9139y10.a(new LW1(c2711a2, 23))));
        c3379cW.S = km1A;
        C2659Zo1 c2659Zo1 = new C2659Zo1(4, (byte) 0);
        C2711a1 c2711a3 = c3379cW.P;
        C6956pr2 c6956pr2 = new C6956pr2(c2711a3, km1A, c2659Zo1);
        KM1 km1 = c3379cW.O;
        KM1 km2 = c3379cW.Q;
        c3379cW.T = C9139y10.a(new CX(new CX(km1, km2, c6956pr2, km1A, km1A), new HI2(c2711a3, km2, km1A, c6956pr2, km1, km1A, km1A), new C5410k52(km1, km1A, c6956pr2, km1A)));
        return c3379cW;
    }

    public void w(float f, float f2, float f3, float f4, int i) {
        ((C7398rW2) this.P).t().e(f, f2, f3, f4, i);
    }

    public long z() {
        long j;
        Parcel parcel = (Parcel) this.P;
        byte b = parcel.readByte();
        if (b == 1) {
            j = 4294967296L;
        } else {
            j = b == 2 ? 8589934592L : 0L;
        }
        if (!C3566dB2.a(j, 0L)) {
            return Xa3.p(parcel.readFloat(), j);
        }
        C3566dB2[] c3566dB2Arr = C3298cB2.b;
        return C3298cB2.c;
    }

    public /* synthetic */ LW1(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    public LW1(Looper looper) {
        this.O = 2;
        HandlerC5267jZ2 handlerC5267jZ2 = new HandlerC5267jZ2(looper);
        Looper.getMainLooper();
        this.P = handlerC5267jZ2;
    }

    public LW1(boolean z) {
        this.O = 6;
        this.P = new AtomicBoolean(z);
    }

    public LW1(int i) {
        this.O = i;
        switch (i) {
            case 29:
                this.P = new SparseArray(10);
                break;
            default:
                this.P = new V20(C2688Zv2.h, TimeUnit.MINUTES);
                break;
        }
    }

    public LW1(EditText editText) {
        this.O = 5;
        LS1 ls1 = new LS1();
        Re3.e(editText, "editText cannot be null");
        ls1.O = new RA0(editText);
        this.P = ls1;
    }

    public LW1(String str) {
        this.O = 19;
        Parcel parcelObtain = Parcel.obtain();
        this.P = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }
}
