package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class Y31 extends AbstractC4710hU {
    public MayaForegroundService R;
    public C2608Zb2 S;
    public String T;
    public C5911ly1[] U;
    public MayaForegroundService V;
    public String W;
    public C5911ly1[] X;
    public String Y;
    public MayaForegroundService Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ MayaForegroundService b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y31(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.b0 = mayaForegroundService;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.a0 = obj;
        this.c0 |= Integer.MIN_VALUE;
        return MayaForegroundService.V(this.b0, null, null, this);
    }
}
