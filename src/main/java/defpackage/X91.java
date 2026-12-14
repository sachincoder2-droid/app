package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class X91 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3937eb1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X91(C3937eb1 c3937eb1, int i) {
        super(3);
        this.P = i;
        this.Q = c3937eb1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C3885eO2 c3885eO2;
        String string;
        Long lK;
        String string2;
        Long lK2;
        C3937eb1 c3937eb1 = this.Q;
        int i = 0;
        switch (this.P) {
            case 0:
                ((Number) obj2).longValue();
                return Boolean.valueOf(C3937eb1.o(c3937eb1, (String) obj, ((Boolean) obj3).booleanValue()));
            case 1:
                return Boolean.valueOf(C3937eb1.s(this.Q, (String) obj, ((Number) obj2).longValue(), ((Number) obj3).longValue(), null));
            default:
                String str = (String) obj;
                long jLongValue = ((Number) obj2).longValue();
                long jLongValue2 = ((Number) obj3).longValue();
                Context context = c3937eb1.a;
                String string3 = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).getString("voice_lag_".concat(str), null);
                if (string3 == null) {
                    string3 = "";
                }
                int i2 = 6;
                List<String> listD0 = AbstractC5868ln2.d0(string3, new char[]{';'}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (String str2 : listD0) {
                    char[] cArr = new char[1];
                    cArr[i] = ':';
                    List listD1 = AbstractC5868ln2.d0(str2, cArr, i, i2);
                    String str3 = (String) AbstractC6552oM.L(i, listD1);
                    if (str3 == null || (string = AbstractC5868ln2.s0(str3).toString()) == null || (lK = AbstractC7743sn2.k(string)) == null) {
                        c3885eO2 = null;
                    } else {
                        long jLongValue3 = lK.longValue();
                        if (jLongValue3 < 0) {
                            c3885eO2 = null;
                        } else {
                            String str4 = (String) AbstractC6552oM.L(1, listD1);
                            c3885eO2 = new C3885eO2(jLongValue3, (str4 == null || (string2 = AbstractC5868ln2.s0(str4).toString()) == null || (lK2 = AbstractC7743sn2.k(string2)) == null) ? -1L : lK2.longValue());
                        }
                    }
                    if (c3885eO2 != null) {
                        arrayList.add(c3885eO2);
                    }
                    context = context;
                    i = 0;
                    i2 = 6;
                }
                AbstractC0094Ax.d(0, context, "maya_agentic").putString("voice_lag_".concat(str), AbstractC6552oM.Q(AbstractC6552oM.m0(10, AbstractC6552oM.d0(new C3885eO2(jLongValue, jLongValue2), arrayList)), ";", null, null, C7091qM2.f0, 30)).apply();
                return UG2.a;
        }
    }
}
