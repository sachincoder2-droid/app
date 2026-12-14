package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.core.MayaForegroundService;
import org.json.JSONException;

/* JADX INFO: renamed from: u61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8093u61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C1799Rh1 S;
    public Context T;
    public int U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8093u61(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, boolean z) {
        super(2, interfaceC4174fU);
        this.V = mayaForegroundService;
        this.W = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8093u61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8093u61(interfaceC4174fU, this.V, this.W);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        C1799Rh1 c1799Rh1;
        Context applicationContext;
        String str;
        WL0 wl0;
        long j;
        String str2;
        SharedPreferences sharedPreferences;
        String string;
        XU xu = XU.O;
        int i = this.U;
        MayaForegroundService mayaForegroundService = this.V;
        boolean z = true;
        if (i != 0) {
            if (i == 1) {
                applicationContext = this.T;
                c1799Rh1 = this.S;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            wl0 = (WL0) obj;
            if (!(wl0 instanceof ML0) && !(wl0 instanceof TL0)) {
                z = false;
            }
            if (z) {
                sharedPreferences = mayaForegroundService.getApplicationContext().getSharedPreferences("maya_access_block", 0);
                string = sharedPreferences.getString("reason", "");
                if (string != null && string.length() != 0) {
                    sharedPreferences.edit().remove("reason").remove("at").apply();
                }
                GD0 gd0 = MayaForegroundService.T5;
                GD0.i();
                AbstractC3806e6.c("ACCESS unblocked by server");
                MayaForegroundService.G3(mayaForegroundService, this.W, false, 2);
            } else if (wl0 instanceof NL0) {
                SharedPreferences.Editor editorEdit = mayaForegroundService.getApplicationContext().getSharedPreferences("maya_access_block", 0).edit();
                str2 = ((NL0) wl0).a;
                if (AbstractC8011tn2.o(str2)) {
                    str2 = "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo.";
                }
                editorEdit.putString("reason", str2).putLong("at", System.currentTimeMillis()).apply();
                GD0 gd1 = MayaForegroundService.T5;
                GD0.u(mayaForegroundService.getApplicationContext(), wl0);
                mayaForegroundService.stopSelf();
            } else {
                if (wl0 instanceof PL0) {
                    GD0 gd2 = MayaForegroundService.T5;
                    j = ((PL0) wl0).a;
                    if (j > 0) {
                        MayaForegroundService.w7 = j;
                    }
                }
                GD0 gd3 = MayaForegroundService.T5;
                GD0.u(mayaForegroundService.getApplicationContext(), wl0);
                mayaForegroundService.stopSelf();
            }
            return UG2.a;
        }
        Gg3.i(obj);
        WM0 wm0V = WM0.w.v(mayaForegroundService.getApplicationContext());
        c1799Rh1 = C1799Rh1.U;
        applicationContext = mayaForegroundService.getApplicationContext();
        if (wm0V.s()) {
            this.S = c1799Rh1;
            this.T = applicationContext;
            this.U = 1;
            obj = wm0V.q(this);
            if (obj == xu) {
                return xu;
            }
        } else {
            str = "";
        }
        this.S = null;
        this.T = null;
        this.U = 2;
        obj = c1799Rh1.c(this, applicationContext, str);
        if (obj == xu) {
            return xu;
        }
        wl0 = (WL0) obj;
        if (!(wl0 instanceof ML0)) {
            z = false;
        }
        if (z) {
            sharedPreferences = mayaForegroundService.getApplicationContext().getSharedPreferences("maya_access_block", 0);
            string = sharedPreferences.getString("reason", "");
            if (string != null) {
                sharedPreferences.edit().remove("reason").remove("at").apply();
            }
            GD0 gd4 = MayaForegroundService.T5;
            GD0.i();
            AbstractC3806e6.c("ACCESS unblocked by server");
            MayaForegroundService.G3(mayaForegroundService, this.W, false, 2);
        } else if (wl0 instanceof NL0) {
            SharedPreferences.Editor editorEdit2 = mayaForegroundService.getApplicationContext().getSharedPreferences("maya_access_block", 0).edit();
            str2 = ((NL0) wl0).a;
            if (AbstractC8011tn2.o(str2)) {
                str2 = "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo.";
            }
            editorEdit2.putString("reason", str2).putLong("at", System.currentTimeMillis()).apply();
            GD0 gd5 = MayaForegroundService.T5;
            GD0.u(mayaForegroundService.getApplicationContext(), wl0);
            mayaForegroundService.stopSelf();
        } else {
            if (wl0 instanceof PL0) {
                GD0 gd6 = MayaForegroundService.T5;
                j = ((PL0) wl0).a;
                if (j > 0) {
                    MayaForegroundService.w7 = j;
                }
            }
            GD0 gd7 = MayaForegroundService.T5;
            GD0.u(mayaForegroundService.getApplicationContext(), wl0);
            mayaForegroundService.stopSelf();
        }
        return UG2.a;
        str = (String) obj;
        this.S = null;
        this.T = null;
        this.U = 2;
        obj = c1799Rh1.c(this, applicationContext, str);
        if (obj == xu) {
            return xu;
        }
        wl0 = (WL0) obj;
        if (!(wl0 instanceof ML0)) {
            z = false;
        }
        if (z) {
            sharedPreferences = mayaForegroundService.getApplicationContext().getSharedPreferences("maya_access_block", 0);
            string = sharedPreferences.getString("reason", "");
            if (string != null) {
                sharedPreferences.edit().remove("reason").remove("at").apply();
            }
            GD0 gd8 = MayaForegroundService.T5;
            GD0.i();
            AbstractC3806e6.c("ACCESS unblocked by server");
            MayaForegroundService.G3(mayaForegroundService, this.W, false, 2);
        } else if (wl0 instanceof NL0) {
            SharedPreferences.Editor editorEdit3 = mayaForegroundService.getApplicationContext().getSharedPreferences("maya_access_block", 0).edit();
            str2 = ((NL0) wl0).a;
            if (AbstractC8011tn2.o(str2)) {
                str2 = "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo.";
            }
            editorEdit3.putString("reason", str2).putLong("at", System.currentTimeMillis()).apply();
            GD0 gd9 = MayaForegroundService.T5;
            GD0.u(mayaForegroundService.getApplicationContext(), wl0);
            mayaForegroundService.stopSelf();
        } else {
            if (wl0 instanceof PL0) {
                GD0 gd10 = MayaForegroundService.T5;
                j = ((PL0) wl0).a;
                if (j > 0) {
                    MayaForegroundService.w7 = j;
                }
            }
            GD0 gd11 = MayaForegroundService.T5;
            GD0.u(mayaForegroundService.getApplicationContext(), wl0);
            mayaForegroundService.stopSelf();
        }
        return UG2.a;
    }
}
