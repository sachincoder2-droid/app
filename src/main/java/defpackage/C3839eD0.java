package defpackage;

import android.media.MediaPlayer;
import com.getmaya.android.R;

/* JADX INFO: renamed from: eD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3839eD0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6517oD0 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC2232Vl2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3839eD0(C6517oD0 c6517oD0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c6517oD0;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3839eD0 c3839eD0 = (C3839eD0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3839eD0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3839eD0(this.S, this.T, this.U, (InterfaceC6123mk1) this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C6517oD0 c6517oD0 = this.S;
        if (c6517oD0.g == null && !c6517oD0.s) {
            MediaPlayer mediaPlayerC = c6517oD0.c(c6517oD0.a, false, new C6249nD0(c6517oD0, 0), new C6249nD0(c6517oD0, 1));
            c6517oD0.g = mediaPlayerC;
            if (mediaPlayerC != null) {
                mediaPlayerC.setOnCompletionListener(new C5445kD0(c6517oD0, 0));
            }
            c6517oD0.h = c6517oD0.c(R.raw.intro_bed, true, new C6249nD0(c6517oD0, 2), C4643hD0.S);
            c6517oD0.i = c6517oD0.c(R.raw.intro_yes, false, new C6249nD0(c6517oD0, 3), C4643hD0.T);
        }
        if (AbstractC4911iD0.c(this.T) && !AbstractC4911iD0.b(this.U)) {
            boolean zBooleanValue = ((Boolean) ((InterfaceC6123mk1) this.V).getValue()).booleanValue();
            c6517oD0.o = true;
            c6517oD0.p = zBooleanValue;
            c6517oD0.w = true;
            c6517oD0.e();
        }
        return UG2.a;
    }
}
