package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6201n3 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6201n3(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int i = 0;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
        switch (this.P) {
            case 0:
                String str = (String) obj;
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                while (i < length) {
                    char cCharAt = str.charAt(i);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                    i++;
                }
                interfaceC6123mk2.setValue(AbstractC5868ln2.p0(4, sb.toString()));
                interfaceC6123mk1.setValue("");
                break;
            case 1:
                interfaceC6123mk2.setValue(AbstractC5868ln2.p0(32, (String) obj));
                interfaceC6123mk1.setValue(null);
                break;
            case 2:
                Set set = BrowserActivity.q0;
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case 3:
                interfaceC6123mk2.setValue(Float.valueOf(((Number) obj).floatValue()));
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case 4:
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) obj;
                interfaceC6123mk2.setValue(Float.valueOf(C1935Sp1.f(interfaceC7876tI0.g(0L))));
                interfaceC6123mk1.setValue(Integer.valueOf((int) (interfaceC7876tI0.S() & 4294967295L)));
                break;
            case 5:
                interfaceC6123mk2.setValue(((String) obj).toUpperCase(Locale.ROOT));
                interfaceC6123mk1.setValue("");
                break;
            case 6:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(null);
                break;
            case 7:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(null);
                break;
            case 8:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(null);
                break;
            case 9:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(null);
                break;
            case 10:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(null);
                break;
            case 11:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(null);
                break;
            case 12:
                String str2 = (String) obj;
                StringBuilder sb2 = new StringBuilder();
                int length2 = str2.length();
                while (i < length2) {
                    char cCharAt2 = str2.charAt(i);
                    if (Character.digit(cCharAt2, 10) >= 0) {
                        sb2.append(cCharAt2);
                    }
                    i++;
                }
                interfaceC6123mk2.setValue(AbstractC5868ln2.p0(16, sb2.toString()));
                interfaceC6123mk1.setValue(null);
                break;
            case TYPE_UINT32_VALUE:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case TYPE_ENUM_VALUE:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case TYPE_SFIXED32_VALUE:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case 16:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case TYPE_SINT32_VALUE:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            case TYPE_SINT64_VALUE:
                interfaceC6123mk2.setValue((String) obj);
                interfaceC6123mk1.setValue(Boolean.FALSE);
                break;
            default:
                C9465zD1 c9465zD1 = (C9465zD1) AbstractC6552oM.K((List) obj);
                if (c9465zD1 != null) {
                    if (AbstractC8011tn2.o((String) interfaceC6123mk2.getValue())) {
                        interfaceC6123mk2.setValue(c9465zD1.a);
                    }
                    interfaceC6123mk1.setValue(c9465zD1.b);
                }
                break;
        }
        return ug2;
    }
}
