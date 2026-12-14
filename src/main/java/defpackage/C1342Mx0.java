package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Mx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1342Mx0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ S72 U;
    public final /* synthetic */ CG2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1342Mx0(Context context, S72 s72, CG2 cg2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = s72;
        this.V = cg2;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1342Mx0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1342Mx0(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            S72 s72 = this.U;
            C6174mx0 c6174mx0 = new C6174mx0(this.T, s72.i(), s72.f());
            C2296Wb2 c2296Wb2 = C5910ly0.c;
            this.S = 1;
            obj = C6174mx0.i(c6174mx0, "A simple flat illustration of a blue paper aeroplane on a cream background", c2296Wb2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC5370jx0 abstractC5370jx0 = (AbstractC5370jx0) obj;
        boolean z = abstractC5370jx0 instanceof C5102ix0;
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        InterfaceC6123mk1 interfaceC6123mk2 = this.W;
        if (z) {
            interfaceC6123mk2.setValue(Boolean.TRUE);
            C5102ix0 c5102ix0 = (C5102ix0) abstractC5370jx0;
            interfaceC6123mk1.setValue(this.V.a(new Object[]{c5102ix0.c, c5102ix0.b.a()}, R.string.settings_voice_images_worked));
            byte[] bArr = c5102ix0.a;
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            this.Y.setValue(bitmapDecodeByteArray != null ? new C6613ob(bitmapDecodeByteArray) : null);
        } else if (abstractC5370jx0 instanceof C4836hx0) {
            interfaceC6123mk2.setValue(Boolean.FALSE);
            interfaceC6123mk1.setValue(((C4836hx0) abstractC5370jx0).a);
        }
        this.Z.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
