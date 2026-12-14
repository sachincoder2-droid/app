package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.telephony.SmsManager;
import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;

/* JADX INFO: renamed from: d41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3531d41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3531d41(MayaForegroundService mayaForegroundService, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = str;
        this.V = str2;
        this.W = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3531d41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3531d41(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        MayaForegroundService mayaForegroundService = this.T;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = MayaForegroundService.y0(mayaForegroundService, this.U, this.V, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        String str = (String) obj;
        C7273r30 c7273r30Z = C7273r30.c.z(mayaForegroundService.getApplicationContext());
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        String str2 = string;
        if (str2.length() == 0) {
            return EnumC7541s30.P;
        }
        Context context = c7273r30Z.a;
        if (AbstractC4986iW.d(context, "android.permission.SEND_SMS") != 0) {
            return EnumC7541s30.Q;
        }
        StringBuilder sb = new StringBuilder();
        int length = str2.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str2.charAt(i2);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        if (string2.length() > 10) {
            string2 = AbstractC5868ln2.q0(10, string2);
        }
        String strConcat = "sms_".concat(string2);
        SharedPreferences sharedPreferences = c7273r30Z.b;
        long j = sharedPreferences.getLong(strConcat, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j > 0) {
            long j2 = jCurrentTimeMillis - j;
            if (j2 >= 0 && j2 < 1800000) {
                return EnumC7541s30.R;
            }
        }
        String strZ = C8770wd3.Z(c7273r30Z.d(), this.W);
        try {
            SmsManager smsManager = Build.VERSION.SDK_INT >= 31 ? (SmsManager) context.getSystemService(SmsManager.class) : SmsManager.getDefault();
            ArrayList<String> arrayListDivideMessage = smsManager.divideMessage(strZ);
            smsManager.sendMultipartTextMessage(str2, null, arrayListDivideMessage, null, null);
            sharedPreferences.edit().putLong(strConcat, System.currentTimeMillis()).apply();
            arrayListDivideMessage.size();
            return EnumC7541s30.O;
        } catch (Exception unused) {
            return EnumC7541s30.S;
        }
    }
}
