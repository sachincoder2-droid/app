package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class DG extends HH0 implements InterfaceC0139Bi0 {
    public static final DG Q = new DG(1, 0);
    public static final DG R = new DG(1, 1);
    public static final DG S = new DG(1, 2);
    public static final DG T = new DG(1, 3);
    public static final DG U = new DG(1, 4);
    public static final DG V = new DG(1, 5);
    public static final DG W = new DG(1, 6);
    public static final DG X = new DG(1, 7);
    public static final DG Y = new DG(1, 8);
    public static final DG Z = new DG(1, 9);
    public static final DG a0 = new DG(1, 10);
    public static final DG b0 = new DG(1, 11);
    public static final DG c0 = new DG(1, 12);
    public static final DG d0 = new DG(1, 13);
    public static final DG e0 = new DG(1, 14);
    public static final DG f0 = new DG(1, 15);
    public static final DG g0 = new DG(1, 16);
    public static final DG h0 = new DG(1, 17);
    public static final DG i0 = new DG(1, 18);
    public static final DG j0 = new DG(1, 19);
    public static final DG k0 = new DG(1, 20);
    public static final DG l0 = new DG(1, 21);
    public static final DG m0 = new DG(1, 22);
    public static final DG n0 = new DG(1, 23);
    public static final DG o0 = new DG(1, 24);
    public static final DG p0 = new DG(1, 25);
    public static final DG q0 = new DG(1, 26);
    public static final DG r0 = new DG(1, 27);
    public static final DG s0 = new DG(1, 28);
    public static final DG t0 = new DG(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DG(int i, int i2) {
        super(i);
        this.P = i2;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0136  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String str;
        String strE = "";
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                return Boolean.valueOf(AbstractC3434ch3.a((String) obj) != null);
            case 1:
                return ((BI) obj).a;
            case 2:
                return ((VI1) obj).b;
            case 3:
                AbstractC8084u42.g((C5137j42) obj, 1);
                return ug2;
            case 4:
                QU1 qu1 = (QU1) obj;
                qu1.b(0.5f);
                qu1.f(2);
                return ug2;
            case 5:
                return ((BI) obj).c;
            case 6:
                return ((BI) obj).c;
            case 7:
                String str2 = (String) obj;
                return AbstractC5868ln2.l0(str2, ':', str2);
            case 8:
                return "- ".concat((String) obj);
            case 9:
                return ((C2792aJ) obj).a;
            case 10:
                C8951xJ c8951xJ = C8951xJ.a;
                return C8951xJ.c((String) obj);
            case 11:
                return EnumC8415vJ.O;
            case 12:
                return "- ".concat((String) obj);
            case TYPE_UINT32_VALUE:
                PE1 pe1 = (PE1) obj;
                List list = YJ.e;
                int iOrdinal = pe1.d.ordinal();
                if (iOrdinal == 0) {
                    str = "[ ]";
                } else if (iOrdinal == 1) {
                    str = "[>]";
                } else if (iOrdinal == 2) {
                    str = "[x]";
                } else {
                    if (iOrdinal != 3) {
                        throw new C6288nN();
                    }
                    str = "[!]";
                }
                String str3 = pe1.e;
                strE = AbstractC8011tn2.o(str3) ^ true ? AbstractC6079mb1.e("  (", AbstractC5868ln2.p0(90, str3), ")") : "";
                StringBuilder sbI = AbstractC6079mb1.i(str, " ");
                sbI.append(pe1.a);
                sbI.append(". ");
                return NK.h(sbI, pe1.b, strE);
            case TYPE_ENUM_VALUE:
                return ((C3064bK) obj).b;
            case TYPE_SFIXED32_VALUE:
                JSONObject jSONObject = (JSONObject) obj;
                String strOptString = jSONObject.optString("url");
                String strOptString2 = jSONObject.optString("status");
                if (strOptString2 == null) {
                    strE = AbstractC6079mb1.e(" (", jSONObject.optString("status"), ")");
                } else {
                    int iHashCode = strOptString2.hashCode();
                    if (iHashCode != -1661628965) {
                        if (iHashCode != -1309235419) {
                            if (iHashCode != 3322092 || !strOptString2.equals("live")) {
                                strE = AbstractC6079mb1.e(" (", jSONObject.optString("status"), ")");
                            }
                        } else if (strOptString2.equals("expired")) {
                            strE = " (ruki hui — plan khatam)";
                        } else {
                            strE = AbstractC6079mb1.e(" (", jSONObject.optString("status"), ")");
                        }
                    } else if (strOptString2.equals("suspended")) {
                        String strOptString3 = jSONObject.optString("status_reason");
                        if (!(!AbstractC8011tn2.o(strOptString3))) {
                            strOptString3 = null;
                        }
                        String strConcat = strOptString3 != null ? ": ".concat(strOptString3) : null;
                        strE = AbstractC6079mb1.e(" (host ne band ki", strConcat != null ? strConcat : "", ")");
                    } else {
                        strE = AbstractC6079mb1.e(" (", jSONObject.optString("status"), ")");
                    }
                }
                return AbstractC6079mb1.e("- ", strOptString, strE);
            case 16:
                return ((C3064bK) obj).b;
            case TYPE_SINT32_VALUE:
                return ((C4142fM) obj).a.b;
            case TYPE_SINT64_VALUE:
                JSONObject jSONObject2 = (JSONObject) obj;
                String strOptString4 = jSONObject2.optString("name");
                int iOptInt = jSONObject2.optInt("docs");
                strE = jSONObject2.optBoolean("private") ? " (private — sirf tum padh sakte ho)" : "";
                StringBuilder sbL = AbstractC1329Mu.l("- ", iOptInt, strOptString4, ": ", " entries");
                sbL.append(strE);
                return sbL.toString();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((String) obj).concat("\n");
            case 20:
                return ((String) obj).concat("\n");
            case 21:
                return Boolean.valueOf(!AbstractC2894ag3.b(((File) obj).getName(), ".maya"));
            case 22:
                return Boolean.valueOf(((File) obj).isFile());
            case 23:
                long jA = C8427vM.a(((C8427vM) obj).a, GM.t);
                return new C0326Dd(C8427vM.d(jA), C8427vM.h(jA), C8427vM.g(jA), C8427vM.e(jA));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((Number) obj).longValue();
                return ug2;
            case 25:
                return Boolean.valueOf(!(((InterfaceC2631Zh1) obj) instanceof C6032mQ));
            case 26:
                return (KT1) obj;
            case 27:
                KT1 kt1 = (KT1) obj;
                kt1.c.g("Notion-Version", "2022-06-28");
                return kt1;
            case 28:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            default:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        }
    }
}
