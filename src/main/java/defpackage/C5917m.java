package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;

/* JADX INFO: renamed from: m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5917m extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5917m(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5917m) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5917m c5917m = new C5917m(this.U, interfaceC4174fU);
        c5917m.T = obj;
        return c5917m;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        boolean z2;
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
            if (mayaAccessibilityService2 != null) {
                AX ax = AbstractC5651l00.a;
                C6946pp0 c6946pp0 = AbstractC8996xU0.a;
                C5649l c5649l = new C5649l(mayaAccessibilityService2, null);
                this.T = wu;
                this.S = 1;
                obj = AbstractC5030if3.h(c6946pp0, c5649l, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                z = false;
            }
            if (z && this.U.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) {
                Context context = this.U;
                try {
                    C5911ly1 c5911ly1S = C6536oI.s(context);
                    String str = (String) c5911ly1S.O;
                    String str2 = (String) c5911ly1S.P;
                    ContentResolver contentResolver = context.getContentResolver();
                    nu1 = Boolean.valueOf(Settings.Secure.putString(contentResolver, "enabled_accessibility_services", N73.e(Settings.Secure.getString(contentResolver, "enabled_accessibility_services"), str, str2)));
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (!(nu1 instanceof NU1)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("A11Y turn-off self=" + z + " setting=" + z2);
            return Boolean.valueOf(!z || z2);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        if (((Boolean) obj).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            z2 = false;
        } else {
            z2 = false;
        }
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("A11Y turn-off self=" + z + " setting=" + z2);
        return Boolean.valueOf(!z || z2);
    }
}
