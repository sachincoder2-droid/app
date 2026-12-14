package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.tapsend.TapShareActivity;
import com.getmaya.android.telemetry.OpsUploader;

/* JADX INFO: renamed from: w01, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8599w01 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaApplication T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8599w01(MayaApplication mayaApplication, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaApplication;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C8599w01 c8599w01 = (C8599w01) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c8599w01.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8599w01 c8599w01 = new C8599w01(this.T, interfaceC4174fU);
        c8599w01.S = obj;
        return c8599w01;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        MayaApplication mayaApplication = this.T;
        Gg3.i(obj);
        try {
            new Integer(C5281jc2.g.p(mayaApplication).n());
        } catch (Throwable unused) {
        }
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                AbstractC2755a93.a(mayaApplication);
            }
        } catch (Throwable unused2) {
        }
        try {
            C7781sx0 c7781sx0 = OpsUploader.V;
            C7781sx0.i(mayaApplication);
        } catch (Throwable unused3) {
        }
        try {
            AbstractC8368v73.i(mayaApplication, AbstractC8368v73.g(mayaApplication));
        } catch (Throwable unused4) {
        }
        try {
            Context applicationContext = mayaApplication.getApplicationContext();
            C4014es2 c4014es2G = AbstractC8368v73.g(applicationContext);
            int i = (c4014es2G.e >= 29 && c4014es2G.a && c4014es2G.d) ? 1 : 2;
            ComponentName componentName = new ComponentName(applicationContext, (Class<?>) TapShareActivity.class);
            if (applicationContext.getPackageManager().getComponentEnabledSetting(componentName) != i) {
                applicationContext.getPackageManager().setComponentEnabledSetting(componentName, i, 1);
            }
        } catch (Throwable unused5) {
        }
        try {
            C0713Gv2.b(86400000L, mayaApplication);
        } catch (Throwable unused6) {
        }
        try {
            String str = C0016Ad1.e;
            new Integer(Z03.m(mayaApplication));
        } catch (Throwable unused7) {
        }
        return UG2.a;
    }
}
