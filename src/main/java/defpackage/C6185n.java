package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.io.File;

/* JADX INFO: renamed from: n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6185n extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public boolean S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6185n(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6185n) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6185n c6185n = new C6185n(this.V, interfaceC4174fU);
        c6185n.U = obj;
        return c6185n;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        boolean z;
        boolean z2;
        XU xu = XU.O;
        int i = this.T;
        boolean z3 = true;
        if (i == 0) {
            Gg3.i(obj);
            Context context = this.V;
            if (context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") != 0) {
                return Boolean.FALSE;
            }
            C5911ly1 c5911ly1S = C6536oI.s(context);
            String str = (String) c5911ly1S.O;
            String str2 = (String) c5911ly1S.P;
            ContentResolver contentResolver = context.getContentResolver();
            try {
                Settings.Secure.putString(contentResolver, "enabled_accessibility_services", N73.d(Settings.Secure.getString(contentResolver, "enabled_accessibility_services"), str, str2));
                nu1 = Boolean.valueOf(Settings.Secure.putInt(contentResolver, "accessibility_enabled", 1));
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            z = !(nu1 instanceof NU1);
            if (z) {
                this.S = z;
                this.T = 1;
                Object objV = C6536oI.v(4000L, this);
                if (objV == xu) {
                    return xu;
                }
                z2 = z;
                obj = objV;
            } else {
                z3 = false;
                z2 = z;
            }
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("A11Y turn-on wrote=" + z2 + " back=" + z3);
            return Boolean.valueOf(z3);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z2 = this.S;
        Gg3.i(obj);
        if (!((Boolean) obj).booleanValue()) {
            z = z2;
            z3 = false;
            z2 = z;
        }
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("A11Y turn-on wrote=" + z2 + " back=" + z3);
        return Boolean.valueOf(z3);
    }
}
