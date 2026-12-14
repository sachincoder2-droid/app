package defpackage;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaMuxer;
import android.os.Build;
import android.os.Bundle;
import android.util.Range;
import android.util.Size;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: k52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5410k52 implements InterfaceC4075f60, KM1 {
    public static C5410k52 S;
    public Object O;
    public Object P;
    public Object Q;
    public Object R;

    public /* synthetic */ C5410k52(Object obj, Object obj2, Object obj3, Object obj4) {
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
        this.R = obj4;
    }

    public static synchronized C5410k52 i() {
        try {
            if (S == null) {
                S = new C5410k52(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return S;
    }

    @Override // defpackage.InterfaceC4075f60
    public void a(X50 x50) throws Exception {
        VO1 vo1 = (VO1) this.R;
        if (vo1.Z == 3) {
            x50.close();
            throw new AssertionError("Audio is not enabled but audio encoded data is being produced.");
        }
        MediaMuxer mediaMuxer = vo1.y;
        C6397nm c6397nm = (C6397nm) this.Q;
        if (mediaMuxer == null) {
            if (!vo1.o) {
                vo1.Q.b(new C0910It(x50));
                if (vo1.P != null) {
                    vo1.A(c6397nm);
                }
            }
            x50.close();
            return;
        }
        try {
            vo1.H(x50, c6397nm);
            x50.close();
        } catch (Throwable th) {
            try {
                x50.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void b(C0268Co1 c0268Co1) {
        int i;
        if (c0268Co1.b == null && (i = c0268Co1.h) != 0) {
            c0268Co1.b = IconCompat.a(null, "", i);
        }
        IconCompat iconCompat = c0268Co1.b;
        Notification.Action.Builder builderA = AbstractC1723Qo1.a(iconCompat != null ? AbstractC2582Yv0.f(iconCompat, null) : null, c0268Co1.i, c0268Co1.j);
        IS1[] is1Arr = c0268Co1.c;
        if (is1Arr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[is1Arr.length];
            if (is1Arr.length > 0) {
                IS1 is1 = is1Arr[0];
                throw null;
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                AbstractC1515Oo1.c(builderA, remoteInput);
            }
        }
        Bundle bundle = c0268Co1.a;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        boolean z = c0268Co1.d;
        bundle2.putBoolean("android.support.allowGeneratedReplies", z);
        int i2 = Build.VERSION.SDK_INT;
        AbstractC1827Ro1.a(builderA, z);
        int i3 = c0268Co1.f;
        bundle2.putInt("android.support.action.semanticAction", i3);
        if (i2 >= 28) {
            AbstractC2035To1.b(builderA, i3);
        }
        if (i2 >= 29) {
            AbstractC2139Uo1.c(builderA, c0268Co1.g);
        }
        if (i2 >= 31) {
            AbstractC2243Vo1.a(builderA, c0268Co1.k);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", c0268Co1.e);
        AbstractC1515Oo1.b(builderA, bundle2);
        AbstractC1515Oo1.a((Notification.Builder) this.P, AbstractC1515Oo1.d(builderA));
    }

    @Override // defpackage.InterfaceC4075f60
    public void c(O2 o2) {
        ((VO1) this.R).E = o2;
    }

    @Override // defpackage.InterfaceC4075f60
    public void d(W50 w50) {
        if (((VO1) this.R).R == null) {
            ((InterfaceC7379rS) this.P).a(w50);
        }
    }

    public C8540vm e() {
        String strJ = ((Size) this.O) == null ? " resolution" : "";
        if (((W30) this.P) == null) {
            strJ = strJ.concat(" dynamicRange");
        }
        if (((Range) this.Q) == null) {
            strJ = AbstractC3708dj.j(strJ, " expectedFrameRateRange");
        }
        if (strJ.isEmpty()) {
            return new C8540vm((Size) this.O, (W30) this.P, (Range) this.Q, (LQ) this.R);
        }
        throw new IllegalStateException("Missing required properties:".concat(strJ));
    }

    @Override // defpackage.InterfaceC4075f60
    public void f() {
        ((C3229bx) this.O).b(null);
    }

    public void g() {
        ((InterfaceC8062u00) this.R).a();
        ((SD0) this.Q).g(null);
        ((C5181jE0) ((InterfaceC4414gN) this.P)).g(null);
    }

    @Override // defpackage.KM1
    public Object get() {
        return new C3650dW2((Executor) ((KM1) this.O).get(), (Q70) ((KM1) this.P).get(), (YD0) ((KM1) this.Q).get(), (InterfaceC2252Vq2) ((KM1) this.R).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object h(InterfaceC4174fU interfaceC4174fU) {
        C6592oW c6592oW;
        C5410k52 c5410k52;
        C4450gW c4450gW;
        if (interfaceC4174fU instanceof C6592oW) {
            c6592oW = (C6592oW) interfaceC4174fU;
            int i = c6592oW.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6592oW.U = i - Integer.MIN_VALUE;
            } else {
                c6592oW = new C6592oW(this, interfaceC4174fU);
            }
        } else {
            c6592oW = new C6592oW(this, interfaceC4174fU);
        }
        Object objE = c6592oW.S;
        XU xu = XU.O;
        int i2 = c6592oW.U;
        if (i2 == 0) {
            Gg3.i(objE);
            List list = (List) this.Q;
            PW pw = (PW) this.R;
            if (list == null || list.isEmpty()) {
                c6592oW.R = this;
                c6592oW.U = 1;
                objE = PW.e(pw, false, c6592oW);
                if (objE == xu) {
                    return xu;
                }
                c5410k52 = this;
                c4450gW = (C4450gW) objE;
            } else {
                C1252Ma2 c1252Ma2F = pw.f();
                C7395rW c7395rW = new C7395rW(pw, this, null);
                c6592oW.R = this;
                c6592oW.U = 2;
                objE = c1252Ma2F.b(c7395rW, c6592oW);
                if (objE == xu) {
                    return xu;
                }
                c5410k52 = this;
                c4450gW = (C4450gW) objE;
            }
        } else if (i2 == 1) {
            c5410k52 = c6592oW.R;
            Gg3.i(objE);
            c4450gW = (C4450gW) objE;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5410k52 = c6592oW.R;
            Gg3.i(objE);
            c4450gW = (C4450gW) objE;
        }
        ((PW) c5410k52.R).U.n(c4450gW);
        return UG2.a;
    }

    public Size[] j(int i) {
        HashMap map = (HashMap) this.Q;
        if (map.containsKey(Integer.valueOf(i))) {
            if (((Size[]) map.get(Integer.valueOf(i))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) map.get(Integer.valueOf(i))).clone();
        }
        Size[] outputSizes = ((StreamConfigurationMap) ((RF0) this.O).P).getOutputSizes(i);
        if (outputSizes == null || outputSizes.length == 0) {
            return outputSizes;
        }
        Size[] sizeArrF = ((C7131qW2) this.P).f(outputSizes, i);
        map.put(Integer.valueOf(i), sizeArrF);
        return (Size[]) sizeArrF.clone();
    }

    public AbstractC0430Ed k(long j, AbstractC0430Ed abstractC0430Ed, AbstractC0430Ed abstractC0430Ed2) {
        if (((AbstractC0430Ed) this.Q) == null) {
            this.Q = abstractC0430Ed.c();
        }
        AbstractC0430Ed abstractC0430Ed3 = (AbstractC0430Ed) this.Q;
        if (abstractC0430Ed3 == null) {
            abstractC0430Ed3 = null;
        }
        int iB = abstractC0430Ed3.b();
        for (int i = 0; i < iB; i++) {
            AbstractC0430Ed abstractC0430Ed4 = (AbstractC0430Ed) this.Q;
            if (abstractC0430Ed4 == null) {
                abstractC0430Ed4 = null;
            }
            abstractC0430Ed.getClass();
            long j2 = j / 1000000;
            C6093me0 c6093me0A = ((C6361ne0) ((C2659Zo1) this.O).P).a(abstractC0430Ed2.a(i));
            long j3 = c6093me0A.c;
            abstractC0430Ed4.e((((Math.signum(c6093me0A.a) * AbstractC4739hb.a(j3 > 0 ? j2 / j3 : 1.0f).b) * c6093me0A.b) / j3) * 1000.0f, i);
        }
        AbstractC0430Ed abstractC0430Ed5 = (AbstractC0430Ed) this.Q;
        if (abstractC0430Ed5 == null) {
            return null;
        }
        return abstractC0430Ed5;
    }

    public boolean l(Context context) {
        if (((Boolean) this.Q) == null) {
            this.Q = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        ((Boolean) this.P).booleanValue();
        return ((Boolean) this.Q).booleanValue();
    }

    public boolean m(Context context) {
        if (((Boolean) this.P) == null) {
            this.P = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        ((Boolean) this.P).booleanValue();
        return ((Boolean) this.P).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object n(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4992iX1 c4992iX1;
        C5410k52 c5410k52;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        Throwable th;
        C5410k52 c5410k53;
        if (interfaceC4174fU instanceof C4992iX1) {
            c4992iX1 = (C4992iX1) interfaceC4174fU;
            int i = c4992iX1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4992iX1.V = i - Integer.MIN_VALUE;
            } else {
                c4992iX1 = new C4992iX1(this, interfaceC4174fU);
            }
        } else {
            c4992iX1 = new C4992iX1(this, interfaceC4174fU);
        }
        Object obj = c4992iX1.T;
        XU xu = XU.O;
        int i2 = c4992iX1.V;
        UG2 ug2 = UG2.a;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                if (((C4682hN) this.P).h0()) {
                    return ug2;
                }
                c4992iX1.R = this;
                C0772Hk1 c0772Hk1 = (C0772Hk1) this.O;
                c4992iX1.S = c0772Hk1;
                c4992iX1.V = 1;
                if (c0772Hk1.d(c4992iX1, null) == xu) {
                    return xu;
                }
                c5410k52 = this;
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek2 = c4992iX1.S;
                    c5410k53 = c4992iX1.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek2 = interfaceC0460Ek2;
                        ((C4682hN) c5410k53.P).j0(ug2);
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return ug2;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                InterfaceC0460Ek1 interfaceC0460Ek3 = c4992iX1.S;
                c5410k52 = c4992iX1.R;
                Gg3.i(obj);
                interfaceC0460Ek1 = interfaceC0460Ek3;
            }
            if (((C4682hN) c5410k52.P).h0()) {
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                return ug2;
            }
            c4992iX1.R = c5410k52;
            c4992iX1.S = interfaceC0460Ek1;
            c4992iX1.V = 2;
            if (c5410k52.h(c4992iX1) == xu) {
                return xu;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
            c5410k53 = c5410k52;
            ((C4682hN) c5410k53.P).j0(ug2);
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return ug2;
        } catch (Throwable th3) {
            interfaceC0460Ek2 = interfaceC0460Ek1;
            th = th3;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    public C5410k52(int i) {
        switch (i) {
            case 3:
                this.P = null;
                this.Q = new ArrayList();
                this.R = null;
                this.O = "";
                break;
            default:
                this.O = null;
                this.P = null;
                this.Q = null;
                this.R = new ArrayDeque();
                break;
        }
    }
}
