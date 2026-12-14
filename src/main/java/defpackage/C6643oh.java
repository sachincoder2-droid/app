package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: oh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6643oh extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6123mk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6643oh(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(0);
        this.P = i;
        this.Q = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        InterfaceC6123mk1 interfaceC6123mk2 = this.Q;
        switch (this.P) {
            case 0:
                interfaceC6123mk2.setValue(Boolean.FALSE);
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 1:
                interfaceC6123mk2.setValue(null);
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 2:
                interfaceC6123mk2.setValue(null);
                interfaceC6123mk1.setValue(null);
                break;
            case 3:
                BrowserActivity.p(interfaceC6123mk2, false);
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 4:
                Set set = BrowserActivity.q0;
                interfaceC6123mk2.setValue(Boolean.FALSE);
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 5:
                interfaceC6123mk2.setValue(null);
                interfaceC6123mk1.setValue("");
                break;
            case 6:
                interfaceC6123mk2.setValue(Boolean.TRUE);
                interfaceC6123mk1.setValue(null);
                break;
            case 7:
                if (((Boolean) interfaceC6123mk2.getValue()).booleanValue() || ((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    Boolean bool = Boolean.FALSE;
                    interfaceC6123mk2.setValue(bool);
                    interfaceC6123mk1.setValue(bool);
                } else {
                    interfaceC6123mk2.setValue(Boolean.TRUE);
                }
                break;
            case 8:
                interfaceC6123mk2.setValue(Boolean.FALSE);
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 9:
                interfaceC6123mk2.setValue(null);
                interfaceC6123mk1.setValue(Boolean.TRUE);
                break;
            case 10:
                interfaceC6123mk2.setValue(Boolean.FALSE);
                interfaceC6123mk1.setValue("");
                break;
            case 11:
                interfaceC6123mk2.setValue(null);
                interfaceC6123mk1.setValue(LR2.R);
                break;
            case 12:
                interfaceC6123mk2.setValue(null);
                interfaceC6123mk1.setValue(LR2.P);
                break;
            case TYPE_UINT32_VALUE:
                interfaceC6123mk2.setValue(null);
                interfaceC6123mk1.setValue(LR2.Q);
                break;
            case TYPE_ENUM_VALUE:
                C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
                interfaceC6123mk1.setValue((C1980Ta2) interfaceC6123mk2.getValue());
                break;
            case TYPE_SFIXED32_VALUE:
                if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                    interfaceC6123mk1.setValue(null);
                }
                break;
            case 16:
                if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                    interfaceC6123mk1.setValue(null);
                }
                break;
            case TYPE_SINT32_VALUE:
                interfaceC6123mk2.setValue(Boolean.FALSE);
                interfaceC6123mk1.setValue(null);
                break;
            case TYPE_SINT64_VALUE:
                interfaceC6123mk2.setValue(Boolean.TRUE);
                interfaceC6123mk1.setValue(null);
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC6123mk2.setValue("");
                Bf3.k(interfaceC6123mk1, true);
                break;
            default:
                String str = (String) AbstractC6552oM.K((List) interfaceC6123mk2.getValue());
                interfaceC6123mk1.setValue(new C9529zT1("", "", str == null ? "" : str, "", true));
                break;
        }
        return ug2;
    }
}
