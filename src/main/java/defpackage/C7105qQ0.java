package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: renamed from: qQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7105qQ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ C1058Ke T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7105qQ0(Context context, C1058Ke c1058Ke, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = c1058Ke;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7105qQ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7105qQ0(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            PackageInfo packageInfo = this.S.getPackageManager().getPackageInfo(this.T.b, 0);
            return new C2097Ue(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode, packageInfo.lastUpdateTime);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return null;
        }
    }
}
