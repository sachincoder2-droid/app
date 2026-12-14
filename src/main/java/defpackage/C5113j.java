package defpackage;

import android.content.ContentResolver;
import android.provider.Settings;

/* JADX INFO: renamed from: j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5113j extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ ContentResolver T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5113j(ContentResolver contentResolver, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = contentResolver;
        this.U = str;
        this.V = str2;
        this.W = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5113j) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5113j c5113j = new C5113j(this.T, this.U, this.V, this.W, interfaceC4174fU);
        c5113j.S = obj;
        return c5113j;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        ContentResolver contentResolver = this.T;
        String str = this.U;
        try {
            nu1 = Boolean.valueOf(Settings.Secure.putString(contentResolver, str, N73.d(Settings.Secure.getString(contentResolver, str), this.V, this.W)));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return new OU1(nu1);
    }
}
