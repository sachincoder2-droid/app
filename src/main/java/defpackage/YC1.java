package defpackage;

import android.app.usage.StorageStatsManager;
import android.os.Environment;
import android.os.StatFs;
import android.os.storage.StorageManager;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class YC1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C3038bD1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YC1(C3038bD1 c3038bD1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3038bD1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((YC1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        YC1 yc1 = new YC1(this.T, interfaceC4174fU);
        yc1.S = obj;
        return yc1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object nu1;
        Object nu2;
        Gg3.i(obj);
        try {
            StorageStatsManager storageStatsManager = (StorageStatsManager) this.T.a.getSystemService(StorageStatsManager.class);
            UUID uuid = StorageManager.UUID_DEFAULT;
            nu1 = new C5911ly1(new Long(storageStatsManager.getFreeBytes(uuid)), new Long(storageStatsManager.getTotalBytes(uuid)));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C5911ly1 c5911ly1 = (C5911ly1) nu1;
        if (c5911ly1 == null) {
            try {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                nu2 = new C5911ly1(new Long(statFs.getAvailableBytes()), new Long(statFs.getTotalBytes()));
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            c5911ly1 = (C5911ly1) (nu2 instanceof NU1 ? null : nu2);
        }
        if (c5911ly1 != null) {
            Number number = (Number) c5911ly1.P;
            if (number.longValue() > 0) {
                long jLongValue = ((Number) c5911ly1.O).longValue();
                long jLongValue2 = number.longValue();
                long j = AbstractC9316yf3.j(jLongValue, 0L, jLongValue2);
                String strL = AbstractC3708dj.l(AbstractC0094Ax.n("Phone me ", V53.c(j), " khali hai, kul ", V53.c(jLongValue2), " me se ("), (int) (((jLongValue2 - j) * ((long) 100)) / jLongValue2), "% bhara hai).");
                if (j * ((long) 10) < jLongValue2) {
                    strL = AbstractC3708dj.j(strL, " Jagah kam hai - badi videos, WhatsApp media ya na chalne wale apps hatane se jagah banegi.");
                }
                return AbstractC0094Ax.r("success", "message", strL, true);
            }
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Phone ki storage ka hisaab nahi mil paya.", false);
        if (AbstractC8011tn2.o("blocked_by_os")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "blocked_by_os");
        return jSONObjectR;
    }
}
