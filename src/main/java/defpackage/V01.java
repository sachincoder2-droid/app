package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.ui.browser.BrowserActivity;

/* JADX INFO: loaded from: classes.dex */
public final class V01 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V01(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = str;
    }

    public static final boolean x(Context context, Uri uri, String str) {
        Object nu1;
        try {
            Intent intentAddCategory = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.BROWSABLE");
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intentAddCategory.putExtras(bundle);
            intentAddCategory.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", 1);
            if (!(context instanceof Activity)) {
                intentAddCategory.addFlags(268435456);
            }
            if (str != null) {
                intentAddCategory.setPackage(str);
            }
            context.startActivity(intentAddCategory);
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return !(nu1 instanceof NU1);
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((V01) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        V01 v01 = new V01(interfaceC4174fU, this.T, this.U);
        v01.S = obj;
        return v01;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C2713a11 c2713a11 = C2713a11.a;
        Object objE = C2713a11.e();
        if (objE == null || !((BrowserActivity) objE).m0) {
            objE = null;
        }
        Context context = objE instanceof Context ? (Context) objE : null;
        if (context == null) {
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            context = MayaAccessibilityService.V;
            if (context == null) {
                context = this.T;
            }
        }
        Uri uri = Uri.parse(this.U);
        return Boolean.valueOf(x(context, uri, "com.android.chrome") || x(context, uri, null));
    }
}
