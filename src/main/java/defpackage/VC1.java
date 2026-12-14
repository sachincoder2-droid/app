package defpackage;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.graphics.BitmapFactory;
import java.io.InputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class VC1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3038bD1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VC1(C3038bD1 c3038bD1, String str, int i, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3038bD1;
        this.U = str;
        this.V = i;
        this.W = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((VC1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        VC1 vc1 = new VC1(this.T, this.U, this.V, this.W, interfaceC4174fU);
        vc1.S = obj;
        return vc1;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00c4  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object nu1;
        Object nu2;
        boolean z;
        int stream;
        boolean z2;
        String str = this.U;
        Gg3.i(obj);
        C3038bD1 c3038bD1 = this.T;
        WallpaperManager wallpaperManager = WallpaperManager.getInstance(c3038bD1.a);
        if (!wallpaperManager.isWallpaperSupported() || !wallpaperManager.isSetWallpaperAllowed()) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Is phone pe apps ko wallpaper badalne ki ijazat nahi hai (device policy). Kuch set nahi hua.", false);
            if (!AbstractC8011tn2.o("blocked_by_os")) {
                jSONObjectR.put("_reason", "blocked_by_os");
            }
            return jSONObjectR;
        }
        c3038bD1.getClass();
        try {
            InputStream inputStreamP = c3038bD1.p(str);
            if (inputStreamP != null) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(inputStreamP, null, options);
                    z2 = options.outWidth > 0 && options.outHeight > 0;
                    AbstractC8254uh3.a(inputStreamP, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC8254uh3.a(inputStreamP, th);
                        throw th2;
                    }
                }
            } else {
                z2 = false;
            }
            nu1 = Boolean.valueOf(z2);
        } catch (Throwable th3) {
            nu1 = new NU1(th3);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        if (!((Boolean) nu1).booleanValue()) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' khul nahi paya ya wo picture nahi hai (file nahi mili, ya padhne ki permission nahi). Wallpaper nahi badla."), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR2.put("_reason", "not_found");
            }
            return jSONObjectR2;
        }
        int i = this.V;
        if ((i & 1) != 0) {
            try {
                WallpaperInfo wallpaperInfo = wallpaperManager.getWallpaperInfo();
                nu2 = Boolean.valueOf(AbstractC2894ag3.b(wallpaperInfo != null ? wallpaperInfo.getPackageName() : null, c3038bD1.a.getPackageName()));
            } catch (Throwable th4) {
                nu2 = new NU1(th4);
            }
            Object obj3 = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj3;
            }
            if (((Boolean) nu2).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        try {
            InputStream inputStreamP2 = c3038bD1.p(str);
            if (inputStreamP2 != null) {
                try {
                    stream = wallpaperManager.setStream(inputStreamP2, null, true, i);
                    AbstractC8254uh3.a(inputStreamP2, null);
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        AbstractC8254uh3.a(inputStreamP2, th5);
                        throw th6;
                    }
                }
            } else {
                stream = 0;
            }
            if (stream == 0) {
                JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Phone ne wallpaper lene se mana kar diya - kuch nahi badla.", false);
                if (!AbstractC8011tn2.o("blocked_by_os")) {
                    jSONObjectR3.put("_reason", "blocked_by_os");
                }
                return jSONObjectR3;
            }
            StringBuilder sb = new StringBuilder();
            if (z) {
                sb.append(" Maya ka live wallpaper home screen se hat gaya hai.");
            }
            if ((i & 2) != 0) {
                sb.append(" Kuch phones (MIUI, ColorOS) lock screen pe apna alag wallpaper dikhate hain - wahan na dikhe to unki lock screen setting se lagana padega.");
            }
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(this.W, " pe laga diya.", sb.toString(), new StringBuilder("Wallpaper ")), true);
        } catch (Exception e) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Wallpaper set nahi ho paya: ", e.getClass().getSimpleName(), ". Kuch nahi badla."), false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR4.put("_reason", "error");
            }
            return jSONObjectR4;
        }
    }
}
