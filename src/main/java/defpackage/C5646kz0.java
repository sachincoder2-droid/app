package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: kz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5646kz0 implements InterfaceC3035bC2 {
    public final Context a;
    public final C6174mx0 b;
    public final C9304yd1 c;
    public final C2962ax0 d;
    public final C0772Hk1 e;
    public C6714oy0 f;
    public final C0772Hk1 g;
    public C6714oy0 h;
    public final List i;
    public final C3208br2 j;

    public C5646kz0(Context context, C6174mx0 c6174mx0) {
        this.a = context;
        this.b = c6174mx0;
        this.c = new C9304yd1(context);
        this.d = new C2962ax0(context, c6174mx0);
        C5642ky0 c5642ky0 = C5642ky0.a;
        AbstractC5030if3.f(C5642ky0.b, null, 0, new C4840hy0(null, context.getApplicationContext(), true), 3);
        this.e = AbstractC9162y53.a();
        this.g = AbstractC9162y53.a();
        this.i = AbstractC6820pM.i("generate_image", "generate_quote_image", "get_image_setup", "edit_photo");
        this.j = new C3208br2(new C8864x(this, 29));
    }

    public static final C6982py0 d(C5646kz0 c5646kz0, byte[] bArr) {
        Bitmap bitmapDecodeByteArray;
        c5646kz0.getClass();
        try {
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            bitmapDecodeByteArray = null;
        }
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        int width = bitmapDecodeByteArray.getWidth();
        int height = bitmapDecodeByteArray.getHeight();
        try {
            byte[] bArrB = AbstractC3157bf3.b(bitmapDecodeByteArray);
            bitmapDecodeByteArray.recycle();
            if (bArrB == null || width <= 0 || height <= 0) {
                return null;
            }
            return new C6982py0(bArrB, new C2296Wb2(width, height, "custom", AbstractC1258Mc0.h(width, height, "Edited ", "x")));
        } catch (Throwable th) {
            bitmapDecodeByteArray.recycle();
            throw th;
        }
    }

    public static final C6846pS1 e(C5646kz0 c5646kz0) {
        Object nu1;
        c5646kz0.getClass();
        C3208br2 c3208br2 = c5646kz0.j;
        try {
            String string = ((SharedPreferences) c3208br2.getValue()).getString("left_day", "");
            if (string == null) {
                string = "";
            }
            String string2 = ((SharedPreferences) c3208br2.getValue()).getString("upsell_day", "");
            if (string2 == null) {
                string2 = "";
            }
            String string3 = ((SharedPreferences) c3208br2.getValue()).getString("limit_day", "");
            if (string3 == null) {
                string3 = "";
            }
            nu1 = new C6846pS1(string, string2, string3);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object c6846pS1 = new C6846pS1("", "", "");
        if (nu1 instanceof NU1) {
            nu1 = c6846pS1;
        }
        return (C6846pS1) nu1;
    }

    public static void l(C5646kz0 c5646kz0, String str, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        c5646kz0.getClass();
        try {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) c5646kz0.j.getValue()).edit();
            if (str != null) {
                editorEdit.putString("left_day", str);
            }
            if (str2 != null) {
                editorEdit.putString("upsell_day", str2);
            }
            if (str3 != null) {
                editorEdit.putString("limit_day", str3);
            }
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static String m(C1962Sw0 c1962Sw0, String str) {
        String str2;
        String str3;
        int iC = AbstractC0094Ax.C(c1962Sw0.a);
        if (iC == 0) {
            return "Photo edit NAHI hui: is phone pe iska koi raasta nahi mila — na Gemini/ChatGPT app, na meri apni photo service, na apni image key. User ko teen raaste batao: Play Store se Gemini app (free) install karo; ya Pro Max lo (photo meri apni service pe edit hoti hai, seedhi gallery me); ya Settings → Optional → Image generation me Gemini image key daalo.";
        }
        String str4 = c1962Sw0.b;
        if (iC == 1) {
            return AbstractC6079mb1.f("'", str, "' photo ki tarah khul nahi payi (", str4, ") — edit NAHI hua.");
        }
        if (iC == 2) {
            str2 = "Photo edit NAHI hui — image provider ne mana kar diya: ";
            str3 = ". User ko yahi batao; alag tarah se maangne pe ho sakta hai. Isi photo ko isi baat ke liye kahin aur mat bhejo.";
        } else if (iC == 3) {
            str2 = "Photo edit NAHI hui — image provider abhi rate limit pe hai (";
            str3 = "). Ek-do minute baad dobara try karo.";
        } else if (iC == 4) {
            str2 = "Photo edit NAHI hui — image provider tak pahunch nahi payi, internet check karo (";
            str3 = ").";
        } else {
            if (iC != 5) {
                throw new C6288nN();
            }
            str2 = "Photo edit NAHI hui — ";
            str3 = ". Key ya model ka masla ho to Settings → Optional → Image generation, ya Settings → Voice engine ki OpenRouter key check karo.";
        }
        return AbstractC6079mb1.e(str2, str4, str3);
    }

    public static JSONObject n(String str, JSONObject jSONObject) throws JSONException {
        boolean zOptBoolean = jSONObject.optBoolean("success");
        String string = AbstractC5868ln2.s0(str + " " + jSONObject.optString("message")).toString();
        String strOptString = jSONObject.optString("_reason");
        if (AbstractC8011tn2.o(strOptString)) {
            strOptString = null;
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", string, zOptBoolean);
        if (strOptString != null && !AbstractC8011tn2.o(strOptString)) {
            jSONObjectR.put("_reason", strOptString);
        }
        return jSONObjectR;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.i;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        int i = 0;
        switch (str.hashCode()) {
            case -2015699011:
                if (str.equals("edit_photo")) {
                    return g(jSONObject, interfaceC4174fU);
                }
                break;
            case -1777043951:
                if (str.equals("generate_image")) {
                    if (jSONObject.optBoolean("premium", false)) {
                        return o(interfaceC4174fU);
                    }
                    String strJ = AbstractC0094Ax.j("prompt", jSONObject);
                    String strJ2 = AbstractC0094Ax.j("size", jSONObject);
                    if (AbstractC8011tn2.o(strJ2)) {
                        strJ2 = AbstractC0094Ax.j("orientation", jSONObject);
                    }
                    return h(strJ, strJ2, interfaceC4174fU);
                }
                break;
            case -1385993714:
                if (str.equals("generate_quote_image")) {
                    return r(jSONObject, interfaceC4174fU);
                }
                break;
            case -937217232:
                if (str.equals("get_image_setup")) {
                    ArrayList arrayListJ = this.b.j();
                    if (arrayListJ.isEmpty()) {
                        return AbstractC0094Ax.r("success", "message", "Apni koi image key set nahi hai. Pro Max pe photo meri apni service se banti hai (seedhi gallery me), warna Gemini ya ChatGPT app me. Apni key Settings → Optional → Image generation me daal sakte ho.", true);
                    }
                    ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListJ, 10));
                    for (Object obj : arrayListJ) {
                        int i2 = i + 1;
                        if (i < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        C0615Fx0 c0615Fx0 = (C0615Fx0) obj;
                        arrayList.add(i2 + ". " + c0615Fx0.b + " (" + c0615Fx0.c + (AbstractC8011tn2.o(c0615Fx0.a()) ^ true ? ", ".concat(c0615Fx0.a()) : "") + ")");
                        i = i2;
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye providers set hain, isi order me try karti hoon: ", AbstractC6552oM.Q(arrayList, "; ", null, null, null, 62), ". Ye na chalein to: Pro Max pe photo meri apni service se banti hai (seedhi gallery me), warna Gemini ya ChatGPT app me. Badalna ho to Settings → Optional → Image generation."), true);
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("generate_image"), C7854tC2.a("generate_quote_image"), C7854tC2.a("get_image_setup"), C7854tC2.a("edit_photo"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, C2296Wb2 c2296Wb2, String str2, String str3, String str4, String str5, String str6, InterfaceC4174fU interfaceC4174fU) {
        C8053ty0 c8053ty0;
        String string;
        C7854tC2 c7854tC2;
        int i;
        if (interfaceC4174fU instanceof C8053ty0) {
            c8053ty0 = (C8053ty0) interfaceC4174fU;
            int i2 = c8053ty0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8053ty0.W = i2 - Integer.MIN_VALUE;
            } else {
                c8053ty0 = new C8053ty0(this, interfaceC4174fU);
            }
        } else {
            c8053ty0 = new C8053ty0(this, interfaceC4174fU);
        }
        Object objU = c8053ty0.U;
        Object obj = XU.O;
        int i3 = c8053ty0.W;
        if (i3 == 0) {
            Gg3.i(objU);
            C6446ny0.a.b(str, "edit: ".concat(AbstractC5868ln2.p0(60, str4)), c2296Wb2);
            String strA = c2296Wb2.a();
            String strConcat = str6.length() > 0 ? " ".concat(str6) : "";
            StringBuilder sbN = AbstractC0094Ax.n("Photo edit ho gayi aur NAYI file ban ke gallery me save ho gayi (original waisi ki waisi hai) — '", str3, "' ko edit kiya, ", str2, " se, ");
            AbstractC0707Gu0.p(sbN, strA, ".", strConcat, " Bhejni ho to whatsapp_send_file, post karni ho to post_photo_to_social ko yahi path do. Path: ");
            sbN.append(str);
            string = sbN.toString();
            this.f = new C6714oy0(str5, string, System.currentTimeMillis());
            c7854tC2 = C7854tC2.a;
            c8053ty0.R = c7854tC2;
            c8053ty0.S = string;
            c8053ty0.T = 1;
            c8053ty0.W = 1;
            objU = u(str, c8053ty0);
            if (objU == obj) {
                return obj;
            }
            i = 1;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c8053ty0.T;
            string = c8053ty0.S;
            c7854tC2 = c8053ty0.R;
            Gg3.i(objU);
        }
        return C7854tC2.c(c7854tC2, i != 0, string + objU);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0291 A[LOOP:3: B:98:0x0274->B:103:0x0291, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x0294  */
    /* JADX WARN: Code duplicated, block: B:107:0x029b  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:126:0x0304  */
    /* JADX WARN: Code duplicated, block: B:128:0x0308  */
    /* JADX WARN: Code duplicated, block: B:130:0x0321 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x0322  */
    /* JADX WARN: Code duplicated, block: B:134:0x032b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0335  */
    /* JADX WARN: Code duplicated, block: B:138:0x0340  */
    /* JADX WARN: Code duplicated, block: B:141:0x035c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0376 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:146:0x0377  */
    /* JADX WARN: Code duplicated, block: B:149:0x0396 A[Catch: all -> 0x00ce, TryCatch #4 {all -> 0x00ce, blocks: (B:30:0x00b7, B:36:0x00e8, B:163:0x03fb, B:165:0x03ff, B:168:0x0429, B:169:0x0430, B:147:0x0378, B:149:0x0396, B:151:0x039e, B:157:0x03b5, B:159:0x03d8), top: B:265:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x039e A[Catch: all -> 0x00ce, TryCatch #4 {all -> 0x00ce, blocks: (B:30:0x00b7, B:36:0x00e8, B:163:0x03fb, B:165:0x03ff, B:168:0x0429, B:169:0x0430, B:147:0x0378, B:149:0x0396, B:151:0x039e, B:157:0x03b5, B:159:0x03d8), top: B:265:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x03af  */
    /* JADX WARN: Code duplicated, block: B:154:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:157:0x03b5 A[Catch: all -> 0x00ce, TryCatch #4 {all -> 0x00ce, blocks: (B:30:0x00b7, B:36:0x00e8, B:163:0x03fb, B:165:0x03ff, B:168:0x0429, B:169:0x0430, B:147:0x0378, B:149:0x0396, B:151:0x039e, B:157:0x03b5, B:159:0x03d8), top: B:265:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:161:0x03f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:162:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:165:0x03ff A[Catch: all -> 0x00ce, TryCatch #4 {all -> 0x00ce, blocks: (B:30:0x00b7, B:36:0x00e8, B:163:0x03fb, B:165:0x03ff, B:168:0x0429, B:169:0x0430, B:147:0x0378, B:149:0x0396, B:151:0x039e, B:157:0x03b5, B:159:0x03d8), top: B:265:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0427  */
    /* JADX WARN: Code duplicated, block: B:168:0x0429 A[Catch: all -> 0x00ce, TryCatch #4 {all -> 0x00ce, blocks: (B:30:0x00b7, B:36:0x00e8, B:163:0x03fb, B:165:0x03ff, B:168:0x0429, B:169:0x0430, B:147:0x0378, B:149:0x0396, B:151:0x039e, B:157:0x03b5, B:159:0x03d8), top: B:265:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0430 A[Catch: all -> 0x00ce, TRY_LEAVE, TryCatch #4 {all -> 0x00ce, blocks: (B:30:0x00b7, B:36:0x00e8, B:163:0x03fb, B:165:0x03ff, B:168:0x0429, B:169:0x0430, B:147:0x0378, B:149:0x0396, B:151:0x039e, B:157:0x03b5, B:159:0x03d8), top: B:265:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0453 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:174:0x0458 A[Catch: all -> 0x048c, TryCatch #2 {all -> 0x048c, blocks: (B:172:0x0454, B:174:0x0458, B:177:0x0481, B:182:0x048e, B:184:0x0498), top: B:267:0x0454 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0480  */
    /* JADX WARN: Code duplicated, block: B:177:0x0481 A[Catch: all -> 0x048c, TryCatch #2 {all -> 0x048c, blocks: (B:172:0x0454, B:174:0x0458, B:177:0x0481, B:182:0x048e, B:184:0x0498), top: B:267:0x0454 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x048e A[Catch: all -> 0x048c, TryCatch #2 {all -> 0x048c, blocks: (B:172:0x0454, B:174:0x0458, B:177:0x0481, B:182:0x048e, B:184:0x0498), top: B:267:0x0454 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0498 A[Catch: all -> 0x048c, TRY_LEAVE, TryCatch #2 {all -> 0x048c, blocks: (B:172:0x0454, B:174:0x0458, B:177:0x0481, B:182:0x048e, B:184:0x0498), top: B:267:0x0454 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x04c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:187:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:190:0x04da A[Catch: all -> 0x050b, TRY_LEAVE, TryCatch #1 {all -> 0x050b, blocks: (B:188:0x04d4, B:190:0x04da, B:198:0x050f, B:200:0x0517, B:202:0x051b, B:204:0x0523, B:232:0x05aa, B:234:0x05b6, B:240:0x05dd, B:207:0x054d, B:220:0x0573, B:221:0x0578, B:225:0x0582, B:228:0x0595), top: B:266:0x04d4 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0503 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:193:0x0504  */
    /* JADX WARN: Code duplicated, block: B:198:0x050f A[Catch: all -> 0x050b, TRY_ENTER, TryCatch #1 {all -> 0x050b, blocks: (B:188:0x04d4, B:190:0x04da, B:198:0x050f, B:200:0x0517, B:202:0x051b, B:204:0x0523, B:232:0x05aa, B:234:0x05b6, B:240:0x05dd, B:207:0x054d, B:220:0x0573, B:221:0x0578, B:225:0x0582, B:228:0x0595), top: B:266:0x04d4 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0517 A[Catch: all -> 0x050b, TryCatch #1 {all -> 0x050b, blocks: (B:188:0x04d4, B:190:0x04da, B:198:0x050f, B:200:0x0517, B:202:0x051b, B:204:0x0523, B:232:0x05aa, B:234:0x05b6, B:240:0x05dd, B:207:0x054d, B:220:0x0573, B:221:0x0578, B:225:0x0582, B:228:0x0595), top: B:266:0x04d4 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x059c  */
    /* JADX WARN: Code duplicated, block: B:231:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:234:0x05b6 A[Catch: all -> 0x050b, TRY_LEAVE, TryCatch #1 {all -> 0x050b, blocks: (B:188:0x04d4, B:190:0x04da, B:198:0x050f, B:200:0x0517, B:202:0x051b, B:204:0x0523, B:232:0x05aa, B:234:0x05b6, B:240:0x05dd, B:207:0x054d, B:220:0x0573, B:221:0x0578, B:225:0x0582, B:228:0x0595), top: B:266:0x04d4 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x05d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:237:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:240:0x05dd A[Catch: all -> 0x050b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x050b, blocks: (B:188:0x04d4, B:190:0x04da, B:198:0x050f, B:200:0x0517, B:202:0x051b, B:204:0x0523, B:232:0x05aa, B:234:0x05b6, B:240:0x05dd, B:207:0x054d, B:220:0x0573, B:221:0x0578, B:225:0x0582, B:228:0x0595), top: B:266:0x04d4 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x05f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:243:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:247:0x0605  */
    /* JADX WARN: Code duplicated, block: B:248:0x0607 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x004d, B:244:0x05fc, B:245:0x05ff, B:248:0x0607, B:19:0x0061, B:238:0x05d9, B:22:0x006b, B:194:0x0505), top: B:265:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x061e  */
    /* JADX WARN: Code duplicated, block: B:256:0x0623  */
    /* JADX WARN: Code duplicated, block: B:258:0x0630  */
    /* JADX WARN: Code duplicated, block: B:263:0x063b  */
    /* JADX WARN: Code duplicated, block: B:271:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x021c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x02b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x029f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:74:0x0206  */
    /* JADX WARN: Code duplicated, block: B:77:0x0222  */
    /* JADX WARN: Code duplicated, block: B:82:0x023a  */
    /* JADX WARN: Code duplicated, block: B:83:0x023d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0244  */
    /* JADX WARN: Code duplicated, block: B:89:0x024e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0269  */
    /* JADX WARN: Code duplicated, block: B:97:0x0270  */
    /* JADX WARN: Instruction removed from duplicated block: B:157:0x03b5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:165:0x03ff, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:174:0x0458, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00cf: MOVE (r4 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:34:0x00cf */
    public final Object g(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C8321uy0 c8321uy0;
        Object obj;
        String strI;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        AbstractC4644hD1 c4108fD1;
        Iterator it3;
        String str;
        AbstractC4644hD1 c3840eD1;
        Iterator it4;
        String str2;
        String str3;
        int i;
        C5646kz0 c5646kz0;
        List list;
        Object objH;
        Object obj2;
        C5646kz0 c5646kz1;
        String str4;
        JSONObject jSONObjectR;
        AbstractC7785sy0 abstractC7785sy0;
        JSONObject jSONObjectR2;
        String str5;
        C9036xd1 c9036xd1;
        C0772Hk1 c0772Hk1;
        C9036xd1 c9036xd2;
        String str6;
        JSONObject jSONObjectR3;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        String str7;
        C6714oy0 c6714oy0;
        String str8;
        Object objH2;
        List list2;
        JSONObject jSONObject2;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        byte[] bArr;
        String str9;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        InterfaceC0460Ek1 interfaceC0460Ek4;
        C9036xd1 c9036xd3;
        C2378Ww0 c2378Ww0;
        D40 d40;
        String str10;
        String str11;
        String str12;
        Object obj3;
        C5646kz0 c5646kz2;
        Object objH3;
        Object obj4;
        String str13;
        Object obj5;
        String str14;
        boolean zContains;
        C5646kz0 c5646kz3;
        Object obj6;
        String str15;
        Object obj7;
        AbstractC2274Vw0 abstractC2274Vw0;
        Object obj8;
        JSONObject jSONObject3;
        Object obj9;
        Object obj10;
        if (interfaceC4174fU instanceof C8321uy0) {
            c8321uy0 = (C8321uy0) interfaceC4174fU;
            int i2 = c8321uy0.c0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8321uy0.c0 = i2 - Integer.MIN_VALUE;
            } else {
                c8321uy0 = new C8321uy0(this, interfaceC4174fU);
            }
        } else {
            c8321uy0 = new C8321uy0(this, interfaceC4174fU);
        }
        C8321uy0 c8321uy1 = c8321uy0;
        Object objH4 = c8321uy1.a0;
        Object obj11 = XU.O;
        int i3 = c8321uy1.c0;
        D40 d41 = D40.O;
        String str16 = "error";
        String str17 = "needs_input";
        try {
            try {
                switch (i3) {
                    case 0:
                        strI = AbstractC7896tN0.i(objH4, jSONObject, "instruction");
                        if (AbstractC8011tn2.o(strI)) {
                            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Photo me kya badalna hai wo to batao — background, style, ya kuch hatana?", false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR4.put("_reason", "needs_input");
                            }
                            return jSONObjectR4;
                        }
                        if (!this.c.d()) {
                            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Gallery/files ki permission OFF hai (Maya app ki Settings → Advanced → Permissions → 'Gallery aur files' → Allow karo), phir photo edit kar dungi 🥺.", false);
                            if (!AbstractC8011tn2.o("needs_permission")) {
                                jSONObjectR5.put("_reason", "needs_permission");
                            }
                            return jSONObjectR5;
                        }
                        Set set = AbstractC4644hD1.a;
                        String strOptString = jSONObject.optString("photo");
                        String strOptString2 = jSONObject.optString("person");
                        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(strOptString).toString(), '\"', '\'');
                        String string = AbstractC5868ln2.s0(strOptString2).toString();
                        if (strT0.length() <= 0) {
                            if (string.length() > 0) {
                                if (AbstractC4644hD1.a.contains(AbstractC5868ln2.s0(string).toString().toLowerCase(Locale.ROOT))) {
                                    str3 = "";
                                } else {
                                    str3 = string;
                                }
                                c4108fD1 = new C4108fD1(str3);
                            } else {
                                List listH = AbstractC4644hD1.d.h(0, strT0.toLowerCase(Locale.ROOT));
                                arrayList = new ArrayList();
                                for (Object obj12 : listH) {
                                    if (((String) obj12).length() > 0) {
                                        arrayList.add(obj12);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    c4108fD1 = C3573dD1.e;
                                } else if (arrayList.isEmpty()) {
                                    it4 = arrayList.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            str2 = (String) it4.next();
                                            Iterator it5 = it4;
                                            if (!AbstractC4644hD1.a.contains(str2) || AbstractC4644hD1.c.contains(str2)) {
                                                it4 = it5;
                                            }
                                        } else if (!arrayList.isEmpty()) {
                                            it = arrayList.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    it2 = it;
                                                    if (AbstractC4644hD1.a.contains((String) it.next())) {
                                                        c4108fD1 = new C4108fD1("");
                                                    } else {
                                                        it = it2;
                                                    }
                                                }
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    str = (String) it3.next();
                                                    if (AbstractC4644hD1.b.contains(str)) {
                                                    }
                                                }
                                            }
                                        }
                                        c4108fD1 = C3573dD1.e;
                                    }
                                } else if (!arrayList.isEmpty()) {
                                    it = arrayList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            it2 = it;
                                            if (AbstractC4644hD1.a.contains((String) it.next())) {
                                                c4108fD1 = new C4108fD1("");
                                            } else {
                                                it = it2;
                                            }
                                        } else {
                                            if (!arrayList.isEmpty()) {
                                                it3 = arrayList.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        str = (String) it3.next();
                                                        if (AbstractC4644hD1.b.contains(str)) {
                                                        }
                                                    }
                                                }
                                            }
                                            c4108fD1 = C3573dD1.e;
                                        }
                                    }
                                } else {
                                    if (!arrayList.isEmpty()) {
                                        it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                str = (String) it3.next();
                                                if (AbstractC4644hD1.b.contains(str) && !AbstractC4644hD1.c.contains(str)) {
                                                    c3840eD1 = new C3840eD1(strT0);
                                                }
                                            }
                                        }
                                    }
                                    c4108fD1 = C3573dD1.e;
                                }
                            }
                            c3840eD1 = c4108fD1;
                        } else if (AbstractC6089md1.b(strT0)) {
                            c3840eD1 = new C4376gD1(strT0);
                        } else if (AbstractC6089md1.c(strT0)) {
                            c3840eD1 = new C3305cD1(strT0);
                        } else {
                            if (AbstractC6089md1.c.contains(AbstractC6089md1.a(strT0))) {
                                c3840eD1 = new C3840eD1(strT0);
                            } else {
                                if (string.length() > 0) {
                                    if (AbstractC4644hD1.a.contains(AbstractC5868ln2.s0(string).toString().toLowerCase(Locale.ROOT))) {
                                        str3 = "";
                                    } else {
                                        str3 = string;
                                    }
                                    c4108fD1 = new C4108fD1(str3);
                                } else {
                                    List listH2 = AbstractC4644hD1.d.h(0, strT0.toLowerCase(Locale.ROOT));
                                    arrayList = new ArrayList();
                                    while (r3.hasNext()) {
                                        if (((String) obj12).length() > 0) {
                                            arrayList.add(obj12);
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        c4108fD1 = C3573dD1.e;
                                    } else if (arrayList.isEmpty()) {
                                        it4 = arrayList.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                str2 = (String) it4.next();
                                                Iterator it6 = it4;
                                                if (!AbstractC4644hD1.a.contains(str2)) {
                                                }
                                                it4 = it6;
                                            } else if (!arrayList.isEmpty()) {
                                                it = arrayList.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        it2 = it;
                                                        if (AbstractC4644hD1.a.contains((String) it.next())) {
                                                            c4108fD1 = new C4108fD1("");
                                                        } else {
                                                            it = it2;
                                                        }
                                                    }
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                it3 = arrayList.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        str = (String) it3.next();
                                                        if (AbstractC4644hD1.b.contains(str)) {
                                                        }
                                                    }
                                                }
                                            }
                                            c4108fD1 = C3573dD1.e;
                                        }
                                    } else if (!arrayList.isEmpty()) {
                                        if (!arrayList.isEmpty()) {
                                            it3 = arrayList.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    str = (String) it3.next();
                                                    if (AbstractC4644hD1.b.contains(str)) {
                                                    }
                                                }
                                            }
                                        }
                                        c4108fD1 = C3573dD1.e;
                                    } else {
                                        it = arrayList.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                it2 = it;
                                                if (AbstractC4644hD1.a.contains((String) it.next())) {
                                                    c4108fD1 = new C4108fD1("");
                                                } else {
                                                    it = it2;
                                                }
                                            } else {
                                                if (!arrayList.isEmpty()) {
                                                    it3 = arrayList.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            str = (String) it3.next();
                                                            if (AbstractC4644hD1.b.contains(str)) {
                                                            }
                                                        }
                                                    }
                                                }
                                                c4108fD1 = C3573dD1.e;
                                            }
                                        }
                                    }
                                }
                                c3840eD1 = c4108fD1;
                            }
                        }
                        i = AbstractC9316yf3.i(jSONObject.optInt("pick", 1), 1, 20);
                        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                        C9393yy0 c9393yy0 = new C9393yy0(this, null);
                        c8321uy1.R = this;
                        c8321uy1.S = strI;
                        c8321uy1.T = c3840eD1;
                        c8321uy1.Z = i;
                        c8321uy1.c0 = 1;
                        objH4 = AbstractC5030if3.h(executorC8203uX, c9393yy0, c8321uy1);
                        if (objH4 == obj11) {
                            return obj11;
                        }
                        c5646kz0 = this;
                        list = (List) objH4;
                        if (list.isEmpty()) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "Photo edit NAHI hui: is phone pe iska koi raasta nahi mila — na Gemini/ChatGPT app, na meri apni photo service, na apni image key. User ko teen raaste batao: Play Store se Gemini app (free) install karo; ya Pro Max lo (photo meri apni service pe edit hoti hai, seedhi gallery me); ya Settings → Optional → Image generation me Gemini image key daalo.", false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put("_reason", "needs_input");
                            }
                            return jSONObjectR;
                        }
                        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                        C9125xy0 c9125xy0 = new C9125xy0(c5646kz0, c3840eD1, i, null);
                        c8321uy1.R = c5646kz0;
                        c8321uy1.S = strI;
                        c8321uy1.T = list;
                        c8321uy1.c0 = 2;
                        objH = AbstractC5030if3.h(executorC8203uX2, c9125xy0, c8321uy1);
                        if (objH == obj11) {
                            return obj11;
                        }
                        obj2 = objH;
                        c5646kz1 = c5646kz0;
                        str4 = strI;
                        abstractC7785sy0 = (AbstractC7785sy0) obj2;
                        if (!(abstractC7785sy0 instanceof C7517ry0)) {
                            if (!(abstractC7785sy0 instanceof C7250qy0)) {
                                throw new C6288nN();
                            }
                            C7250qy0 c7250qy0 = (C7250qy0) abstractC7785sy0;
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", c7250qy0.a, false);
                            str5 = c7250qy0.b;
                            if (str5 != null && !AbstractC8011tn2.o(str5)) {
                                jSONObjectR2.put("_reason", str5);
                            }
                            return jSONObjectR2;
                        }
                        c9036xd1 = ((C7517ry0) abstractC7785sy0).a;
                        if (c9036xd1.c != EnumC8768wd1.O) {
                            str6 = c9036xd1.d;
                            if (!AbstractC8011tn2.u(str6, "image/", false)) {
                                jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(new StringBuilder("'"), c9036xd1.a, "' photo nahi hai (", str6, ") — main sirf photo edit kar sakti hoon."), false);
                                if (!AbstractC8011tn2.o("not_found")) {
                                    jSONObjectR3.put("_reason", "not_found");
                                }
                                return jSONObjectR3;
                            }
                        }
                        c0772Hk1 = c5646kz1.e;
                        c8321uy1.R = c5646kz1;
                        c8321uy1.S = str4;
                        c8321uy1.T = list;
                        c8321uy1.U = c9036xd1;
                        c8321uy1.V = c0772Hk1;
                        c8321uy1.c0 = 3;
                        if (c0772Hk1.d(c8321uy1, null) == obj11) {
                            return obj11;
                        }
                        c9036xd2 = c9036xd1;
                        interfaceC0460Ek1 = c0772Hk1;
                        str7 = c9036xd2.b.toString() + " | " + str4;
                        c6714oy0 = c5646kz1.f;
                        if (c6714oy0 != null) {
                            if (AbstractC2894ag3.b(c6714oy0.a, str7)) {
                                str8 = "_reason";
                                if (System.currentTimeMillis() - c6714oy0.c < 90000) {
                                }
                                if (c6714oy0 != null) {
                                    String str18 = "Ye edit abhi-abhi ho chuka hai, dobara nahi kiya. " + c6714oy0.b;
                                    jSONObject2 = new JSONObject();
                                    jSONObject2.put("success", true);
                                    jSONObject2.put("message", str18);
                                    obj5 = interfaceC0460Ek1;
                                }
                                ((C0772Hk1) obj5).f(null);
                                return jSONObject2;
                            }
                            str8 = "_reason";
                            c6714oy0 = null;
                            if (c6714oy0 != null) {
                                String str19 = "Ye edit abhi-abhi ho chuka hai, dobara nahi kiya. " + c6714oy0.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put("success", true);
                                jSONObject2.put("message", str19);
                                obj5 = interfaceC0460Ek1;
                            }
                            ((C0772Hk1) obj5).f(null);
                            return jSONObject2;
                        }
                        str8 = "_reason";
                        ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                        C8589vy0 c8589vy0 = new C8589vy0(c5646kz1, c9036xd2, null);
                        c8321uy1.R = c5646kz1;
                        c8321uy1.S = str4;
                        c8321uy1.T = list;
                        c8321uy1.U = c9036xd2;
                        c8321uy1.V = interfaceC0460Ek1;
                        c8321uy1.W = str7;
                        c8321uy1.c0 = 4;
                        objH2 = AbstractC5030if3.h(executorC8203uX3, c8589vy0, c8321uy1);
                        if (objH2 == obj11) {
                            return obj11;
                        }
                        list2 = list;
                        objH4 = objH2;
                        interfaceC0460Ek2 = interfaceC0460Ek1;
                        bArr = (byte[]) objH4;
                        if (bArr == null) {
                            String str20 = "'" + c9036xd2.a + "' khul nahi payi — file hat gayi hai ya bahut badi hai. Edit NAHI hua.";
                            jSONObject2 = new JSONObject();
                            jSONObject2.put("success", false);
                            jSONObject2.put("message", str20);
                            if (AbstractC8011tn2.o("error")) {
                                obj5 = interfaceC0460Ek2;
                            } else {
                                jSONObject2.put(str8, "error");
                                obj5 = interfaceC0460Ek2;
                            }
                        } else {
                            AX ax = AbstractC5651l00.a;
                            str9 = str8;
                            C8857wy0 c8857wy0 = new C8857wy0(c5646kz1, bArr, null);
                            c8321uy1.R = c5646kz1;
                            c8321uy1.S = str4;
                            c8321uy1.T = list2;
                            c8321uy1.U = c9036xd2;
                            c8321uy1.V = interfaceC0460Ek2;
                            c8321uy1.W = str7;
                            c8321uy1.c0 = 5;
                            objH4 = AbstractC5030if3.h(ax, c8857wy0, c8321uy1);
                            interfaceC0460Ek3 = interfaceC0460Ek2;
                            if (objH4 == obj11) {
                                return obj11;
                            }
                            C9036xd1 c9036xd4 = c9036xd2;
                            interfaceC0460Ek4 = interfaceC0460Ek3;
                            c9036xd3 = c9036xd4;
                            try {
                                c2378Ww0 = (C2378Ww0) objH4;
                                if (c2378Ww0 == null) {
                                    String str21 = "'" + c9036xd3.a + "' photo ki tarah khul nahi payi (decode nahi hui) — edit NAHI hua.";
                                    jSONObject2 = new JSONObject();
                                    jSONObject2.put("success", false);
                                    jSONObject2.put("message", str21);
                                    if (AbstractC8011tn2.o("error")) {
                                        jSONObject2.put(str9, "error");
                                    }
                                    obj5 = interfaceC0460Ek4;
                                } else {
                                    d40 = d41;
                                    str10 = str9;
                                    if (list2.contains(d40)) {
                                        C2962ax0 c2962ax0 = c5646kz1.d;
                                        c8321uy1.R = c5646kz1;
                                        c8321uy1.S = str4;
                                        c8321uy1.T = list2;
                                        c8321uy1.U = c9036xd3;
                                        c8321uy1.V = interfaceC0460Ek4;
                                        c8321uy1.W = str7;
                                        str11 = "";
                                        c8321uy1.X = str11;
                                        c8321uy1.Y = c2378Ww0;
                                        c5646kz2 = c5646kz1;
                                        c8321uy1.c0 = 6;
                                        c2962ax0.getClass();
                                        str12 = str7;
                                        objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new C2690Zw0(str4, c2962ax0, c2378Ww0, null), c8321uy1);
                                        if (objH3 == obj11) {
                                            return obj11;
                                        }
                                        obj4 = interfaceC0460Ek4;
                                        c5646kz1 = c5646kz2;
                                        c9036xd3 = c9036xd3;
                                        str13 = str4;
                                        list2 = list2;
                                        objH4 = objH3;
                                        c2378Ww0 = c2378Ww0;
                                        try {
                                            abstractC2274Vw0 = (AbstractC2274Vw0) objH4;
                                            if (abstractC2274Vw0 instanceof C2170Uw0) {
                                                byte[] bArr2 = ((C2170Uw0) abstractC2274Vw0).a;
                                                String str22 = ((C2170Uw0) abstractC2274Vw0).b;
                                                String str23 = c9036xd3.a;
                                                c8321uy1.R = obj4;
                                                c8321uy1.S = null;
                                                c8321uy1.T = null;
                                                c8321uy1.U = null;
                                                c8321uy1.V = null;
                                                c8321uy1.W = null;
                                                c8321uy1.X = null;
                                                c8321uy1.Y = null;
                                                c8321uy1.c0 = 7;
                                                objH4 = c5646kz1.s(bArr2, str22, str23, str13, str12, c8321uy1);
                                                if (objH4 == obj11) {
                                                    return obj11;
                                                }
                                                obj8 = obj4;
                                                jSONObject2 = (JSONObject) objH4;
                                                obj9 = obj8;
                                                obj5 = obj9;
                                            } else {
                                                if (AbstractC2894ag3.b(abstractC2274Vw0, C2066Tw0.a) && (abstractC2274Vw0 instanceof C1962Sw0)) {
                                                    if (((C1962Sw0) abstractC2274Vw0).a != 3) {
                                                        String str24 = ((C1962Sw0) abstractC2274Vw0).b;
                                                        c5646kz1.getClass();
                                                        str11 = "Tumhari apni image key se edit nahi hui (" + AbstractC5868ln2.p0(100, str24) + ") - Settings → Optional → Image generation, ya Voice engine ki OpenRouter key check kar lena.";
                                                    } else {
                                                        String str25 = c9036xd3.a;
                                                        c5646kz1.getClass();
                                                        String strM = m((C1962Sw0) abstractC2274Vw0, str25);
                                                        int iC = AbstractC0094Ax.C(((C1962Sw0) abstractC2274Vw0).a);
                                                        if (iC == 0) {
                                                            str16 = str17;
                                                        } else if (iC != 1) {
                                                            if (iC == 2) {
                                                                str16 = "blocked_by_policy";
                                                            } else if (iC == 3 || iC == 4) {
                                                                str16 = "unreachable";
                                                            } else if (iC != 5) {
                                                                throw new C6288nN();
                                                            }
                                                        }
                                                        JSONObject jSONObject4 = new JSONObject();
                                                        jSONObject4.put("success", false);
                                                        jSONObject4.put("message", strM);
                                                        if (!AbstractC8011tn2.o(str16)) {
                                                            jSONObject4.put(str10, str16);
                                                        }
                                                        obj5 = obj4;
                                                        jSONObject2 = jSONObject4;
                                                    }
                                                }
                                                str4 = str13;
                                                obj3 = obj4;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            obj11 = obj4;
                                            ((C0772Hk1) obj11).f(null);
                                            throw th;
                                        }
                                    } else {
                                        str11 = r10;
                                        str12 = str7;
                                        obj3 = interfaceC0460Ek4;
                                    }
                                    str14 = str12;
                                    zContains = list2.contains(d40);
                                    if (list2.contains(D40.P)) {
                                        String str26 = c9036xd3.a;
                                        c8321uy1.R = c5646kz1;
                                        c8321uy1.S = obj3;
                                        c8321uy1.T = str11;
                                        c8321uy1.U = null;
                                        c8321uy1.V = null;
                                        c8321uy1.W = null;
                                        c8321uy1.X = null;
                                        c8321uy1.Y = null;
                                        c8321uy1.c0 = 8;
                                        objH4 = c5646kz1.w(c2378Ww0, str4, str26, str14, zContains, c8321uy1);
                                        if (objH4 == obj11) {
                                            return obj11;
                                        }
                                        c5646kz3 = c5646kz1;
                                        obj7 = obj3;
                                        str15 = str11;
                                        jSONObject3 = (JSONObject) objH4;
                                        obj10 = obj7;
                                        jSONObject2 = jSONObject3;
                                        if (str15.length() == 0) {
                                            obj9 = obj10;
                                        } else {
                                            c5646kz3.getClass();
                                            jSONObject2 = n(str15, jSONObject2);
                                            obj9 = obj10;
                                        }
                                        obj5 = obj9;
                                    } else {
                                        c8321uy1.R = c5646kz1;
                                        c8321uy1.S = obj3;
                                        c8321uy1.T = str11;
                                        c8321uy1.U = null;
                                        c8321uy1.V = null;
                                        c8321uy1.W = null;
                                        c8321uy1.X = null;
                                        c8321uy1.Y = null;
                                        c8321uy1.c0 = 9;
                                        objH4 = c5646kz1.k(c2378Ww0, str4, zContains, c8321uy1);
                                        if (objH4 == obj11) {
                                            return obj11;
                                        }
                                        c5646kz3 = c5646kz1;
                                        obj6 = obj3;
                                        str15 = str11;
                                        jSONObject3 = (JSONObject) objH4;
                                        obj10 = obj6;
                                        jSONObject2 = jSONObject3;
                                        if (str15.length() == 0) {
                                            obj9 = obj10;
                                        } else {
                                            c5646kz3.getClass();
                                            jSONObject2 = n(str15, jSONObject2);
                                            obj9 = obj10;
                                        }
                                        obj5 = obj9;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj11 = interfaceC0460Ek4;
                                ((C0772Hk1) obj11).f(null);
                                throw th;
                            }
                        }
                        ((C0772Hk1) obj5).f(null);
                        return jSONObject2;
                    case 1:
                        i = c8321uy1.Z;
                        c3840eD1 = (AbstractC4644hD1) c8321uy1.T;
                        strI = (String) c8321uy1.S;
                        c5646kz0 = (C5646kz0) c8321uy1.R;
                        Gg3.i(objH4);
                        list = (List) objH4;
                        if (list.isEmpty()) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "Photo edit NAHI hui: is phone pe iska koi raasta nahi mila — na Gemini/ChatGPT app, na meri apni photo service, na apni image key. User ko teen raaste batao: Play Store se Gemini app (free) install karo; ya Pro Max lo (photo meri apni service pe edit hoti hai, seedhi gallery me); ya Settings → Optional → Image generation me Gemini image key daalo.", false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put("_reason", "needs_input");
                            }
                            return jSONObjectR;
                        }
                        ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
                        C9125xy0 c9125xy1 = new C9125xy0(c5646kz0, c3840eD1, i, null);
                        c8321uy1.R = c5646kz0;
                        c8321uy1.S = strI;
                        c8321uy1.T = list;
                        c8321uy1.c0 = 2;
                        objH = AbstractC5030if3.h(executorC8203uX4, c9125xy1, c8321uy1);
                        if (objH == obj11) {
                            return obj11;
                        }
                        obj2 = objH;
                        c5646kz1 = c5646kz0;
                        str4 = strI;
                        abstractC7785sy0 = (AbstractC7785sy0) obj2;
                        if (!(abstractC7785sy0 instanceof C7517ry0)) {
                            if (!(abstractC7785sy0 instanceof C7250qy0)) {
                                throw new C6288nN();
                            }
                            C7250qy0 c7250qy1 = (C7250qy0) abstractC7785sy0;
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", c7250qy1.a, false);
                            str5 = c7250qy1.b;
                            if (str5 != null) {
                                jSONObjectR2.put("_reason", str5);
                            }
                            return jSONObjectR2;
                        }
                        c9036xd1 = ((C7517ry0) abstractC7785sy0).a;
                        if (c9036xd1.c != EnumC8768wd1.O) {
                            str6 = c9036xd1.d;
                            if (!AbstractC8011tn2.u(str6, "image/", false)) {
                                jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(new StringBuilder("'"), c9036xd1.a, "' photo nahi hai (", str6, ") — main sirf photo edit kar sakti hoon."), false);
                                if (!AbstractC8011tn2.o("not_found")) {
                                    jSONObjectR3.put("_reason", "not_found");
                                }
                                return jSONObjectR3;
                            }
                        }
                        c0772Hk1 = c5646kz1.e;
                        c8321uy1.R = c5646kz1;
                        c8321uy1.S = str4;
                        c8321uy1.T = list;
                        c8321uy1.U = c9036xd1;
                        c8321uy1.V = c0772Hk1;
                        c8321uy1.c0 = 3;
                        if (c0772Hk1.d(c8321uy1, null) == obj11) {
                            return obj11;
                        }
                        c9036xd2 = c9036xd1;
                        interfaceC0460Ek1 = c0772Hk1;
                        str7 = c9036xd2.b.toString() + " | " + str4;
                        c6714oy0 = c5646kz1.f;
                        if (c6714oy0 != null) {
                            if (AbstractC2894ag3.b(c6714oy0.a, str7)) {
                                str8 = "_reason";
                                if (System.currentTimeMillis() - c6714oy0.c < 90000) {
                                }
                                if (c6714oy0 != null) {
                                    String str110 = "Ye edit abhi-abhi ho chuka hai, dobara nahi kiya. " + c6714oy0.b;
                                    jSONObject2 = new JSONObject();
                                    jSONObject2.put("success", true);
                                    jSONObject2.put("message", str110);
                                    obj5 = interfaceC0460Ek1;
                                }
                                ((C0772Hk1) obj5).f(null);
                                return jSONObject2;
                            }
                            str8 = "_reason";
                            c6714oy0 = null;
                            if (c6714oy0 != null) {
                                String str111 = "Ye edit abhi-abhi ho chuka hai, dobara nahi kiya. " + c6714oy0.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put("success", true);
                                jSONObject2.put("message", str111);
                                obj5 = interfaceC0460Ek1;
                            }
                            ((C0772Hk1) obj5).f(null);
                            return jSONObject2;
                        }
                        str8 = "_reason";
                        ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
                        C8589vy0 c8589vy1 = new C8589vy0(c5646kz1, c9036xd2, null);
                        c8321uy1.R = c5646kz1;
                        c8321uy1.S = str4;
                        c8321uy1.T = list;
                        c8321uy1.U = c9036xd2;
                        c8321uy1.V = interfaceC0460Ek1;
                        c8321uy1.W = str7;
                        c8321uy1.c0 = 4;
                        objH2 = AbstractC5030if3.h(executorC8203uX5, c8589vy1, c8321uy1);
                        if (objH2 == obj11) {
                            return obj11;
                        }
                        list2 = list;
                        objH4 = objH2;
                        interfaceC0460Ek2 = interfaceC0460Ek1;
                        bArr = (byte[]) objH4;
                        if (bArr == null) {
                            String str27 = "'" + c9036xd2.a + "' khul nahi payi — file hat gayi hai ya bahut badi hai. Edit NAHI hua.";
                            jSONObject2 = new JSONObject();
                            jSONObject2.put("success", false);
                            jSONObject2.put("message", str27);
                            if (AbstractC8011tn2.o("error")) {
                                obj5 = interfaceC0460Ek2;
                            } else {
                                jSONObject2.put(str8, "error");
                                obj5 = interfaceC0460Ek2;
                            }
                        } else {
                            AX ax2 = AbstractC5651l00.a;
                            str9 = str8;
                            C8857wy0 c8857wy1 = new C8857wy0(c5646kz1, bArr, null);
                            c8321uy1.R = c5646kz1;
                            c8321uy1.S = str4;
                            c8321uy1.T = list2;
                            c8321uy1.U = c9036xd2;
                            c8321uy1.V = interfaceC0460Ek2;
                            c8321uy1.W = str7;
                            c8321uy1.c0 = 5;
                            objH4 = AbstractC5030if3.h(ax2, c8857wy1, c8321uy1);
                            interfaceC0460Ek3 = interfaceC0460Ek2;
                            if (objH4 == obj11) {
                                return obj11;
                            }
                            C9036xd1 c9036xd5 = c9036xd2;
                            interfaceC0460Ek4 = interfaceC0460Ek3;
                            c9036xd3 = c9036xd5;
                            c2378Ww0 = (C2378Ww0) objH4;
                            if (c2378Ww0 == null) {
                                String str28 = "'" + c9036xd3.a + "' photo ki tarah khul nahi payi (decode nahi hui) — edit NAHI hua.";
                                jSONObject2 = new JSONObject();
                                jSONObject2.put("success", false);
                                jSONObject2.put("message", str28);
                                if (AbstractC8011tn2.o("error")) {
                                    jSONObject2.put(str9, "error");
                                }
                                obj5 = interfaceC0460Ek4;
                            } else {
                                d40 = d41;
                                str10 = str9;
                                if (list2.contains(d40)) {
                                    C2962ax0 c2962ax1 = c5646kz1.d;
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = str4;
                                    c8321uy1.T = list2;
                                    c8321uy1.U = c9036xd3;
                                    c8321uy1.V = interfaceC0460Ek4;
                                    c8321uy1.W = str7;
                                    str11 = "";
                                    c8321uy1.X = str11;
                                    c8321uy1.Y = c2378Ww0;
                                    c5646kz2 = c5646kz1;
                                    c8321uy1.c0 = 6;
                                    c2962ax1.getClass();
                                    str12 = str7;
                                    objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new C2690Zw0(str4, c2962ax1, c2378Ww0, null), c8321uy1);
                                    if (objH3 == obj11) {
                                        return obj11;
                                    }
                                    obj4 = interfaceC0460Ek4;
                                    c5646kz1 = c5646kz2;
                                    c9036xd3 = c9036xd3;
                                    str13 = str4;
                                    list2 = list2;
                                    objH4 = objH3;
                                    c2378Ww0 = c2378Ww0;
                                    abstractC2274Vw0 = (AbstractC2274Vw0) objH4;
                                    if (abstractC2274Vw0 instanceof C2170Uw0) {
                                        byte[] bArr3 = ((C2170Uw0) abstractC2274Vw0).a;
                                        String str29 = ((C2170Uw0) abstractC2274Vw0).b;
                                        String str210 = c9036xd3.a;
                                        c8321uy1.R = obj4;
                                        c8321uy1.S = null;
                                        c8321uy1.T = null;
                                        c8321uy1.U = null;
                                        c8321uy1.V = null;
                                        c8321uy1.W = null;
                                        c8321uy1.X = null;
                                        c8321uy1.Y = null;
                                        c8321uy1.c0 = 7;
                                        objH4 = c5646kz1.s(bArr3, str29, str210, str13, str12, c8321uy1);
                                        if (objH4 == obj11) {
                                            return obj11;
                                        }
                                        obj8 = obj4;
                                        jSONObject2 = (JSONObject) objH4;
                                        obj9 = obj8;
                                        obj5 = obj9;
                                    } else if (AbstractC2894ag3.b(abstractC2274Vw0, C2066Tw0.a)) {
                                        str4 = str13;
                                        obj3 = obj4;
                                    } else {
                                        str4 = str13;
                                        obj3 = obj4;
                                    }
                                } else {
                                    str11 = r10;
                                    str12 = str7;
                                    obj3 = interfaceC0460Ek4;
                                }
                                str14 = str12;
                                zContains = list2.contains(d40);
                                if (list2.contains(D40.P)) {
                                    String str211 = c9036xd3.a;
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 8;
                                    objH4 = c5646kz1.w(c2378Ww0, str4, str211, str14, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj7 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj7;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                } else {
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 9;
                                    objH4 = c5646kz1.k(c2378Ww0, str4, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj6 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj6;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                }
                            }
                        }
                        ((C0772Hk1) obj5).f(null);
                        return jSONObject2;
                    case 2:
                        List list3 = (List) c8321uy1.T;
                        String str30 = (String) c8321uy1.S;
                        C5646kz0 c5646kz4 = (C5646kz0) c8321uy1.R;
                        Gg3.i(objH4);
                        obj2 = objH4;
                        str4 = str30;
                        d41 = d41;
                        list = list3;
                        c5646kz1 = c5646kz4;
                        abstractC7785sy0 = (AbstractC7785sy0) obj2;
                        if (!(abstractC7785sy0 instanceof C7517ry0)) {
                            if (!(abstractC7785sy0 instanceof C7250qy0)) {
                                throw new C6288nN();
                            }
                            C7250qy0 c7250qy2 = (C7250qy0) abstractC7785sy0;
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", c7250qy2.a, false);
                            str5 = c7250qy2.b;
                            if (str5 != null) {
                                jSONObjectR2.put("_reason", str5);
                            }
                            return jSONObjectR2;
                        }
                        c9036xd1 = ((C7517ry0) abstractC7785sy0).a;
                        if (c9036xd1.c != EnumC8768wd1.O) {
                            str6 = c9036xd1.d;
                            if (!AbstractC8011tn2.u(str6, "image/", false)) {
                                jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(new StringBuilder("'"), c9036xd1.a, "' photo nahi hai (", str6, ") — main sirf photo edit kar sakti hoon."), false);
                                if (!AbstractC8011tn2.o("not_found")) {
                                    jSONObjectR3.put("_reason", "not_found");
                                }
                                return jSONObjectR3;
                            }
                        }
                        c0772Hk1 = c5646kz1.e;
                        c8321uy1.R = c5646kz1;
                        c8321uy1.S = str4;
                        c8321uy1.T = list;
                        c8321uy1.U = c9036xd1;
                        c8321uy1.V = c0772Hk1;
                        c8321uy1.c0 = 3;
                        if (c0772Hk1.d(c8321uy1, null) == obj11) {
                            return obj11;
                        }
                        c9036xd2 = c9036xd1;
                        interfaceC0460Ek1 = c0772Hk1;
                        str7 = c9036xd2.b.toString() + " | " + str4;
                        c6714oy0 = c5646kz1.f;
                        if (c6714oy0 != null) {
                            if (AbstractC2894ag3.b(c6714oy0.a, str7)) {
                                str8 = "_reason";
                                if (System.currentTimeMillis() - c6714oy0.c < 90000) {
                                }
                                if (c6714oy0 != null) {
                                    String str112 = "Ye edit abhi-abhi ho chuka hai, dobara nahi kiya. " + c6714oy0.b;
                                    jSONObject2 = new JSONObject();
                                    jSONObject2.put("success", true);
                                    jSONObject2.put("message", str112);
                                    obj5 = interfaceC0460Ek1;
                                }
                                ((C0772Hk1) obj5).f(null);
                                return jSONObject2;
                            }
                            str8 = "_reason";
                            c6714oy0 = null;
                            if (c6714oy0 != null) {
                                String str113 = "Ye edit abhi-abhi ho chuka hai, dobara nahi kiya. " + c6714oy0.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put("success", true);
                                jSONObject2.put("message", str113);
                                obj5 = interfaceC0460Ek1;
                            }
                            ((C0772Hk1) obj5).f(null);
                            return jSONObject2;
                        }
                        str8 = "_reason";
                        ExecutorC8203uX executorC8203uX6 = AbstractC5651l00.b;
                        C8589vy0 c8589vy2 = new C8589vy0(c5646kz1, c9036xd2, null);
                        c8321uy1.R = c5646kz1;
                        c8321uy1.S = str4;
                        c8321uy1.T = list;
                        c8321uy1.U = c9036xd2;
                        c8321uy1.V = interfaceC0460Ek1;
                        c8321uy1.W = str7;
                        c8321uy1.c0 = 4;
                        objH2 = AbstractC5030if3.h(executorC8203uX6, c8589vy2, c8321uy1);
                        if (objH2 == obj11) {
                            return obj11;
                        }
                        list2 = list;
                        objH4 = objH2;
                        interfaceC0460Ek2 = interfaceC0460Ek1;
                        bArr = (byte[]) objH4;
                        if (bArr == null) {
                            String str212 = "'" + c9036xd2.a + "' khul nahi payi — file hat gayi hai ya bahut badi hai. Edit NAHI hua.";
                            jSONObject2 = new JSONObject();
                            jSONObject2.put("success", false);
                            jSONObject2.put("message", str212);
                            if (AbstractC8011tn2.o("error")) {
                                obj5 = interfaceC0460Ek2;
                            } else {
                                jSONObject2.put(str8, "error");
                                obj5 = interfaceC0460Ek2;
                            }
                        } else {
                            AX ax3 = AbstractC5651l00.a;
                            str9 = str8;
                            C8857wy0 c8857wy2 = new C8857wy0(c5646kz1, bArr, null);
                            c8321uy1.R = c5646kz1;
                            c8321uy1.S = str4;
                            c8321uy1.T = list2;
                            c8321uy1.U = c9036xd2;
                            c8321uy1.V = interfaceC0460Ek2;
                            c8321uy1.W = str7;
                            c8321uy1.c0 = 5;
                            objH4 = AbstractC5030if3.h(ax3, c8857wy2, c8321uy1);
                            interfaceC0460Ek3 = interfaceC0460Ek2;
                            if (objH4 == obj11) {
                                return obj11;
                            }
                            C9036xd1 c9036xd6 = c9036xd2;
                            interfaceC0460Ek4 = interfaceC0460Ek3;
                            c9036xd3 = c9036xd6;
                            c2378Ww0 = (C2378Ww0) objH4;
                            if (c2378Ww0 == null) {
                                String str213 = "'" + c9036xd3.a + "' photo ki tarah khul nahi payi (decode nahi hui) — edit NAHI hua.";
                                jSONObject2 = new JSONObject();
                                jSONObject2.put("success", false);
                                jSONObject2.put("message", str213);
                                if (AbstractC8011tn2.o("error")) {
                                    jSONObject2.put(str9, "error");
                                }
                                obj5 = interfaceC0460Ek4;
                            } else {
                                d40 = d41;
                                str10 = str9;
                                if (list2.contains(d40)) {
                                    C2962ax0 c2962ax2 = c5646kz1.d;
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = str4;
                                    c8321uy1.T = list2;
                                    c8321uy1.U = c9036xd3;
                                    c8321uy1.V = interfaceC0460Ek4;
                                    c8321uy1.W = str7;
                                    str11 = "";
                                    c8321uy1.X = str11;
                                    c8321uy1.Y = c2378Ww0;
                                    c5646kz2 = c5646kz1;
                                    c8321uy1.c0 = 6;
                                    c2962ax2.getClass();
                                    str12 = str7;
                                    objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new C2690Zw0(str4, c2962ax2, c2378Ww0, null), c8321uy1);
                                    if (objH3 == obj11) {
                                        return obj11;
                                    }
                                    obj4 = interfaceC0460Ek4;
                                    c5646kz1 = c5646kz2;
                                    c9036xd3 = c9036xd3;
                                    str13 = str4;
                                    list2 = list2;
                                    objH4 = objH3;
                                    c2378Ww0 = c2378Ww0;
                                    abstractC2274Vw0 = (AbstractC2274Vw0) objH4;
                                    if (abstractC2274Vw0 instanceof C2170Uw0) {
                                        byte[] bArr4 = ((C2170Uw0) abstractC2274Vw0).a;
                                        String str214 = ((C2170Uw0) abstractC2274Vw0).b;
                                        String str215 = c9036xd3.a;
                                        c8321uy1.R = obj4;
                                        c8321uy1.S = null;
                                        c8321uy1.T = null;
                                        c8321uy1.U = null;
                                        c8321uy1.V = null;
                                        c8321uy1.W = null;
                                        c8321uy1.X = null;
                                        c8321uy1.Y = null;
                                        c8321uy1.c0 = 7;
                                        objH4 = c5646kz1.s(bArr4, str214, str215, str13, str12, c8321uy1);
                                        if (objH4 == obj11) {
                                            return obj11;
                                        }
                                        obj8 = obj4;
                                        jSONObject2 = (JSONObject) objH4;
                                        obj9 = obj8;
                                        obj5 = obj9;
                                    } else if (AbstractC2894ag3.b(abstractC2274Vw0, C2066Tw0.a)) {
                                        str4 = str13;
                                        obj3 = obj4;
                                    } else {
                                        str4 = str13;
                                        obj3 = obj4;
                                    }
                                } else {
                                    str11 = r10;
                                    str12 = str7;
                                    obj3 = interfaceC0460Ek4;
                                }
                                str14 = str12;
                                zContains = list2.contains(d40);
                                if (list2.contains(D40.P)) {
                                    String str216 = c9036xd3.a;
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 8;
                                    objH4 = c5646kz1.w(c2378Ww0, str4, str216, str14, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj7 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj7;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                } else {
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 9;
                                    objH4 = c5646kz1.k(c2378Ww0, str4, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj6 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj6;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                }
                            }
                        }
                        ((C0772Hk1) obj5).f(null);
                        return jSONObject2;
                    case 3:
                        InterfaceC0460Ek1 interfaceC0460Ek5 = c8321uy1.V;
                        C9036xd1 c9036xd7 = c8321uy1.U;
                        List list4 = (List) c8321uy1.T;
                        str4 = (String) c8321uy1.S;
                        c5646kz1 = (C5646kz0) c8321uy1.R;
                        Gg3.i(objH4);
                        list = list4;
                        str17 = "needs_input";
                        c9036xd2 = c9036xd7;
                        interfaceC0460Ek1 = interfaceC0460Ek5;
                        d41 = d41;
                        str7 = c9036xd2.b.toString() + " | " + str4;
                        c6714oy0 = c5646kz1.f;
                        if (c6714oy0 != null) {
                            if (AbstractC2894ag3.b(c6714oy0.a, str7)) {
                                str8 = "_reason";
                                if (System.currentTimeMillis() - c6714oy0.c < 90000) {
                                }
                                if (c6714oy0 != null) {
                                    String str114 = "Ye edit abhi-abhi ho chuka hai, dobara nahi kiya. " + c6714oy0.b;
                                    jSONObject2 = new JSONObject();
                                    jSONObject2.put("success", true);
                                    jSONObject2.put("message", str114);
                                    obj5 = interfaceC0460Ek1;
                                }
                                ((C0772Hk1) obj5).f(null);
                                return jSONObject2;
                            }
                            str8 = "_reason";
                            c6714oy0 = null;
                            if (c6714oy0 != null) {
                                String str115 = "Ye edit abhi-abhi ho chuka hai, dobara nahi kiya. " + c6714oy0.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put("success", true);
                                jSONObject2.put("message", str115);
                                obj5 = interfaceC0460Ek1;
                            }
                            ((C0772Hk1) obj5).f(null);
                            return jSONObject2;
                        }
                        str8 = "_reason";
                        ExecutorC8203uX executorC8203uX7 = AbstractC5651l00.b;
                        C8589vy0 c8589vy3 = new C8589vy0(c5646kz1, c9036xd2, null);
                        c8321uy1.R = c5646kz1;
                        c8321uy1.S = str4;
                        c8321uy1.T = list;
                        c8321uy1.U = c9036xd2;
                        c8321uy1.V = interfaceC0460Ek1;
                        c8321uy1.W = str7;
                        c8321uy1.c0 = 4;
                        objH2 = AbstractC5030if3.h(executorC8203uX7, c8589vy3, c8321uy1);
                        if (objH2 == obj11) {
                            return obj11;
                        }
                        list2 = list;
                        objH4 = objH2;
                        interfaceC0460Ek2 = interfaceC0460Ek1;
                        bArr = (byte[]) objH4;
                        if (bArr == null) {
                            String str217 = "'" + c9036xd2.a + "' khul nahi payi — file hat gayi hai ya bahut badi hai. Edit NAHI hua.";
                            jSONObject2 = new JSONObject();
                            jSONObject2.put("success", false);
                            jSONObject2.put("message", str217);
                            if (AbstractC8011tn2.o("error")) {
                                obj5 = interfaceC0460Ek2;
                            } else {
                                jSONObject2.put(str8, "error");
                                obj5 = interfaceC0460Ek2;
                            }
                        } else {
                            AX ax4 = AbstractC5651l00.a;
                            str9 = str8;
                            C8857wy0 c8857wy3 = new C8857wy0(c5646kz1, bArr, null);
                            c8321uy1.R = c5646kz1;
                            c8321uy1.S = str4;
                            c8321uy1.T = list2;
                            c8321uy1.U = c9036xd2;
                            c8321uy1.V = interfaceC0460Ek2;
                            c8321uy1.W = str7;
                            c8321uy1.c0 = 5;
                            objH4 = AbstractC5030if3.h(ax4, c8857wy3, c8321uy1);
                            interfaceC0460Ek3 = interfaceC0460Ek2;
                            if (objH4 == obj11) {
                                return obj11;
                            }
                            C9036xd1 c9036xd8 = c9036xd2;
                            interfaceC0460Ek4 = interfaceC0460Ek3;
                            c9036xd3 = c9036xd8;
                            c2378Ww0 = (C2378Ww0) objH4;
                            if (c2378Ww0 == null) {
                                String str218 = "'" + c9036xd3.a + "' photo ki tarah khul nahi payi (decode nahi hui) — edit NAHI hua.";
                                jSONObject2 = new JSONObject();
                                jSONObject2.put("success", false);
                                jSONObject2.put("message", str218);
                                if (AbstractC8011tn2.o("error")) {
                                    jSONObject2.put(str9, "error");
                                }
                                obj5 = interfaceC0460Ek4;
                            } else {
                                d40 = d41;
                                str10 = str9;
                                if (list2.contains(d40)) {
                                    C2962ax0 c2962ax3 = c5646kz1.d;
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = str4;
                                    c8321uy1.T = list2;
                                    c8321uy1.U = c9036xd3;
                                    c8321uy1.V = interfaceC0460Ek4;
                                    c8321uy1.W = str7;
                                    str11 = "";
                                    c8321uy1.X = str11;
                                    c8321uy1.Y = c2378Ww0;
                                    c5646kz2 = c5646kz1;
                                    c8321uy1.c0 = 6;
                                    c2962ax3.getClass();
                                    str12 = str7;
                                    objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new C2690Zw0(str4, c2962ax3, c2378Ww0, null), c8321uy1);
                                    if (objH3 == obj11) {
                                        return obj11;
                                    }
                                    obj4 = interfaceC0460Ek4;
                                    c5646kz1 = c5646kz2;
                                    c9036xd3 = c9036xd3;
                                    str13 = str4;
                                    list2 = list2;
                                    objH4 = objH3;
                                    c2378Ww0 = c2378Ww0;
                                    abstractC2274Vw0 = (AbstractC2274Vw0) objH4;
                                    if (abstractC2274Vw0 instanceof C2170Uw0) {
                                        byte[] bArr5 = ((C2170Uw0) abstractC2274Vw0).a;
                                        String str219 = ((C2170Uw0) abstractC2274Vw0).b;
                                        String str2110 = c9036xd3.a;
                                        c8321uy1.R = obj4;
                                        c8321uy1.S = null;
                                        c8321uy1.T = null;
                                        c8321uy1.U = null;
                                        c8321uy1.V = null;
                                        c8321uy1.W = null;
                                        c8321uy1.X = null;
                                        c8321uy1.Y = null;
                                        c8321uy1.c0 = 7;
                                        objH4 = c5646kz1.s(bArr5, str219, str2110, str13, str12, c8321uy1);
                                        if (objH4 == obj11) {
                                            return obj11;
                                        }
                                        obj8 = obj4;
                                        jSONObject2 = (JSONObject) objH4;
                                        obj9 = obj8;
                                        obj5 = obj9;
                                    } else if (AbstractC2894ag3.b(abstractC2274Vw0, C2066Tw0.a)) {
                                        str4 = str13;
                                        obj3 = obj4;
                                    } else {
                                        str4 = str13;
                                        obj3 = obj4;
                                    }
                                } else {
                                    str11 = r10;
                                    str12 = str7;
                                    obj3 = interfaceC0460Ek4;
                                }
                                str14 = str12;
                                zContains = list2.contains(d40);
                                if (list2.contains(D40.P)) {
                                    String str2111 = c9036xd3.a;
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 8;
                                    objH4 = c5646kz1.w(c2378Ww0, str4, str2111, str14, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj7 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj7;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                } else {
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 9;
                                    objH4 = c5646kz1.k(c2378Ww0, str4, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj6 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj6;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                }
                            }
                        }
                        ((C0772Hk1) obj5).f(null);
                        return jSONObject2;
                    case 4:
                        String str31 = c8321uy1.W;
                        InterfaceC0460Ek1 interfaceC0460Ek6 = c8321uy1.V;
                        c9036xd2 = c8321uy1.U;
                        List list5 = (List) c8321uy1.T;
                        String str32 = (String) c8321uy1.S;
                        c5646kz1 = (C5646kz0) c8321uy1.R;
                        Gg3.i(objH4);
                        str17 = "needs_input";
                        str8 = "_reason";
                        str7 = str31;
                        d41 = d41;
                        list2 = list5;
                        str4 = str32;
                        interfaceC0460Ek2 = interfaceC0460Ek6;
                        bArr = (byte[]) objH4;
                        if (bArr == null) {
                            String str2112 = "'" + c9036xd2.a + "' khul nahi payi — file hat gayi hai ya bahut badi hai. Edit NAHI hua.";
                            jSONObject2 = new JSONObject();
                            jSONObject2.put("success", false);
                            jSONObject2.put("message", str2112);
                            if (AbstractC8011tn2.o("error")) {
                                obj5 = interfaceC0460Ek2;
                            } else {
                                jSONObject2.put(str8, "error");
                                obj5 = interfaceC0460Ek2;
                            }
                        } else {
                            AX ax5 = AbstractC5651l00.a;
                            str9 = str8;
                            C8857wy0 c8857wy4 = new C8857wy0(c5646kz1, bArr, null);
                            c8321uy1.R = c5646kz1;
                            c8321uy1.S = str4;
                            c8321uy1.T = list2;
                            c8321uy1.U = c9036xd2;
                            c8321uy1.V = interfaceC0460Ek2;
                            c8321uy1.W = str7;
                            c8321uy1.c0 = 5;
                            objH4 = AbstractC5030if3.h(ax5, c8857wy4, c8321uy1);
                            interfaceC0460Ek3 = interfaceC0460Ek2;
                            if (objH4 == obj11) {
                                return obj11;
                            }
                            C9036xd1 c9036xd9 = c9036xd2;
                            interfaceC0460Ek4 = interfaceC0460Ek3;
                            c9036xd3 = c9036xd9;
                            c2378Ww0 = (C2378Ww0) objH4;
                            if (c2378Ww0 == null) {
                                String str2113 = "'" + c9036xd3.a + "' photo ki tarah khul nahi payi (decode nahi hui) — edit NAHI hua.";
                                jSONObject2 = new JSONObject();
                                jSONObject2.put("success", false);
                                jSONObject2.put("message", str2113);
                                if (AbstractC8011tn2.o("error")) {
                                    jSONObject2.put(str9, "error");
                                }
                                obj5 = interfaceC0460Ek4;
                            } else {
                                d40 = d41;
                                str10 = str9;
                                if (list2.contains(d40)) {
                                    C2962ax0 c2962ax4 = c5646kz1.d;
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = str4;
                                    c8321uy1.T = list2;
                                    c8321uy1.U = c9036xd3;
                                    c8321uy1.V = interfaceC0460Ek4;
                                    c8321uy1.W = str7;
                                    str11 = "";
                                    c8321uy1.X = str11;
                                    c8321uy1.Y = c2378Ww0;
                                    c5646kz2 = c5646kz1;
                                    c8321uy1.c0 = 6;
                                    c2962ax4.getClass();
                                    str12 = str7;
                                    objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new C2690Zw0(str4, c2962ax4, c2378Ww0, null), c8321uy1);
                                    if (objH3 == obj11) {
                                        return obj11;
                                    }
                                    obj4 = interfaceC0460Ek4;
                                    c5646kz1 = c5646kz2;
                                    c9036xd3 = c9036xd3;
                                    str13 = str4;
                                    list2 = list2;
                                    objH4 = objH3;
                                    c2378Ww0 = c2378Ww0;
                                    abstractC2274Vw0 = (AbstractC2274Vw0) objH4;
                                    if (abstractC2274Vw0 instanceof C2170Uw0) {
                                        byte[] bArr6 = ((C2170Uw0) abstractC2274Vw0).a;
                                        String str2114 = ((C2170Uw0) abstractC2274Vw0).b;
                                        String str2115 = c9036xd3.a;
                                        c8321uy1.R = obj4;
                                        c8321uy1.S = null;
                                        c8321uy1.T = null;
                                        c8321uy1.U = null;
                                        c8321uy1.V = null;
                                        c8321uy1.W = null;
                                        c8321uy1.X = null;
                                        c8321uy1.Y = null;
                                        c8321uy1.c0 = 7;
                                        objH4 = c5646kz1.s(bArr6, str2114, str2115, str13, str12, c8321uy1);
                                        if (objH4 == obj11) {
                                            return obj11;
                                        }
                                        obj8 = obj4;
                                        jSONObject2 = (JSONObject) objH4;
                                        obj9 = obj8;
                                        obj5 = obj9;
                                    } else if (AbstractC2894ag3.b(abstractC2274Vw0, C2066Tw0.a)) {
                                        str4 = str13;
                                        obj3 = obj4;
                                    } else {
                                        str4 = str13;
                                        obj3 = obj4;
                                    }
                                } else {
                                    str11 = r10;
                                    str12 = str7;
                                    obj3 = interfaceC0460Ek4;
                                }
                                str14 = str12;
                                zContains = list2.contains(d40);
                                if (list2.contains(D40.P)) {
                                    String str2116 = c9036xd3.a;
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 8;
                                    objH4 = c5646kz1.w(c2378Ww0, str4, str2116, str14, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj7 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj7;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                } else {
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 9;
                                    objH4 = c5646kz1.k(c2378Ww0, str4, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj6 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj6;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                }
                            }
                        }
                        ((C0772Hk1) obj5).f(null);
                        return jSONObject2;
                    case 5:
                        String str33 = c8321uy1.W;
                        InterfaceC0460Ek1 interfaceC0460Ek7 = c8321uy1.V;
                        c9036xd2 = c8321uy1.U;
                        List list6 = (List) c8321uy1.T;
                        String str34 = (String) c8321uy1.S;
                        c5646kz1 = (C5646kz0) c8321uy1.R;
                        Gg3.i(objH4);
                        str17 = "needs_input";
                        str9 = "_reason";
                        str7 = str33;
                        d41 = d41;
                        list2 = list6;
                        str4 = str34;
                        interfaceC0460Ek3 = interfaceC0460Ek7;
                        C9036xd1 c9036xd10 = c9036xd2;
                        interfaceC0460Ek4 = interfaceC0460Ek3;
                        c9036xd3 = c9036xd10;
                        c2378Ww0 = (C2378Ww0) objH4;
                        if (c2378Ww0 == null) {
                            String str2117 = "'" + c9036xd3.a + "' photo ki tarah khul nahi payi (decode nahi hui) — edit NAHI hua.";
                            jSONObject2 = new JSONObject();
                            jSONObject2.put("success", false);
                            jSONObject2.put("message", str2117);
                            if (AbstractC8011tn2.o("error")) {
                                jSONObject2.put(str9, "error");
                            }
                            obj5 = interfaceC0460Ek4;
                        } else {
                            d40 = d41;
                            str10 = str9;
                            if (list2.contains(d40)) {
                                C2962ax0 c2962ax5 = c5646kz1.d;
                                c8321uy1.R = c5646kz1;
                                c8321uy1.S = str4;
                                c8321uy1.T = list2;
                                c8321uy1.U = c9036xd3;
                                c8321uy1.V = interfaceC0460Ek4;
                                c8321uy1.W = str7;
                                str11 = "";
                                c8321uy1.X = str11;
                                c8321uy1.Y = c2378Ww0;
                                c5646kz2 = c5646kz1;
                                c8321uy1.c0 = 6;
                                c2962ax5.getClass();
                                str12 = str7;
                                objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new C2690Zw0(str4, c2962ax5, c2378Ww0, null), c8321uy1);
                                if (objH3 == obj11) {
                                    return obj11;
                                }
                                obj4 = interfaceC0460Ek4;
                                c5646kz1 = c5646kz2;
                                c9036xd3 = c9036xd3;
                                str13 = str4;
                                list2 = list2;
                                objH4 = objH3;
                                c2378Ww0 = c2378Ww0;
                                abstractC2274Vw0 = (AbstractC2274Vw0) objH4;
                                if (abstractC2274Vw0 instanceof C2170Uw0) {
                                    byte[] bArr7 = ((C2170Uw0) abstractC2274Vw0).a;
                                    String str2118 = ((C2170Uw0) abstractC2274Vw0).b;
                                    String str2119 = c9036xd3.a;
                                    c8321uy1.R = obj4;
                                    c8321uy1.S = null;
                                    c8321uy1.T = null;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 7;
                                    objH4 = c5646kz1.s(bArr7, str2118, str2119, str13, str12, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    obj8 = obj4;
                                    jSONObject2 = (JSONObject) objH4;
                                    obj9 = obj8;
                                    obj5 = obj9;
                                } else if (AbstractC2894ag3.b(abstractC2274Vw0, C2066Tw0.a)) {
                                    str4 = str13;
                                    obj3 = obj4;
                                } else {
                                    str4 = str13;
                                    obj3 = obj4;
                                }
                            } else {
                                str11 = r10;
                                str12 = str7;
                                obj3 = interfaceC0460Ek4;
                            }
                            str14 = str12;
                            zContains = list2.contains(d40);
                            if (list2.contains(D40.P)) {
                                String str21110 = c9036xd3.a;
                                c8321uy1.R = c5646kz1;
                                c8321uy1.S = obj3;
                                c8321uy1.T = str11;
                                c8321uy1.U = null;
                                c8321uy1.V = null;
                                c8321uy1.W = null;
                                c8321uy1.X = null;
                                c8321uy1.Y = null;
                                c8321uy1.c0 = 8;
                                objH4 = c5646kz1.w(c2378Ww0, str4, str21110, str14, zContains, c8321uy1);
                                if (objH4 == obj11) {
                                    return obj11;
                                }
                                c5646kz3 = c5646kz1;
                                obj7 = obj3;
                                str15 = str11;
                                jSONObject3 = (JSONObject) objH4;
                                obj10 = obj7;
                                jSONObject2 = jSONObject3;
                                if (str15.length() == 0) {
                                    obj9 = obj10;
                                } else {
                                    c5646kz3.getClass();
                                    jSONObject2 = n(str15, jSONObject2);
                                    obj9 = obj10;
                                }
                                obj5 = obj9;
                            } else {
                                c8321uy1.R = c5646kz1;
                                c8321uy1.S = obj3;
                                c8321uy1.T = str11;
                                c8321uy1.U = null;
                                c8321uy1.V = null;
                                c8321uy1.W = null;
                                c8321uy1.X = null;
                                c8321uy1.Y = null;
                                c8321uy1.c0 = 9;
                                objH4 = c5646kz1.k(c2378Ww0, str4, zContains, c8321uy1);
                                if (objH4 == obj11) {
                                    return obj11;
                                }
                                c5646kz3 = c5646kz1;
                                obj6 = obj3;
                                str15 = str11;
                                jSONObject3 = (JSONObject) objH4;
                                obj10 = obj6;
                                jSONObject2 = jSONObject3;
                                if (str15.length() == 0) {
                                    obj9 = obj10;
                                } else {
                                    c5646kz3.getClass();
                                    jSONObject2 = n(str15, jSONObject2);
                                    obj9 = obj10;
                                }
                                obj5 = obj9;
                            }
                        }
                        ((C0772Hk1) obj5).f(null);
                        return jSONObject2;
                    case 6:
                        C2378Ww0 c2378Ww1 = c8321uy1.Y;
                        String str35 = c8321uy1.X;
                        String str36 = c8321uy1.W;
                        Object obj13 = c8321uy1.V;
                        c9036xd3 = c8321uy1.U;
                        list2 = (List) c8321uy1.T;
                        str13 = (String) c8321uy1.S;
                        C5646kz0 c5646kz5 = (C5646kz0) c8321uy1.R;
                        try {
                            Gg3.i(objH4);
                            str12 = str36;
                            obj4 = obj13;
                            str17 = "needs_input";
                            c5646kz1 = c5646kz5;
                            d40 = d41;
                            c2378Ww0 = c2378Ww1;
                            str11 = str35;
                            str10 = "_reason";
                            abstractC2274Vw0 = (AbstractC2274Vw0) objH4;
                            if (abstractC2274Vw0 instanceof C2170Uw0) {
                                byte[] bArr8 = ((C2170Uw0) abstractC2274Vw0).a;
                                String str21111 = ((C2170Uw0) abstractC2274Vw0).b;
                                String str21112 = c9036xd3.a;
                                c8321uy1.R = obj4;
                                c8321uy1.S = null;
                                c8321uy1.T = null;
                                c8321uy1.U = null;
                                c8321uy1.V = null;
                                c8321uy1.W = null;
                                c8321uy1.X = null;
                                c8321uy1.Y = null;
                                c8321uy1.c0 = 7;
                                objH4 = c5646kz1.s(bArr8, str21111, str21112, str13, str12, c8321uy1);
                                if (objH4 == obj11) {
                                    return obj11;
                                }
                                obj8 = obj4;
                                jSONObject2 = (JSONObject) objH4;
                                obj9 = obj8;
                                obj5 = obj9;
                            } else if (AbstractC2894ag3.b(abstractC2274Vw0, C2066Tw0.a)) {
                                str4 = str13;
                                obj3 = obj4;
                                str14 = str12;
                                zContains = list2.contains(d40);
                                if (list2.contains(D40.P)) {
                                    String str21113 = c9036xd3.a;
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 8;
                                    objH4 = c5646kz1.w(c2378Ww0, str4, str21113, str14, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj7 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj7;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                } else {
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 9;
                                    objH4 = c5646kz1.k(c2378Ww0, str4, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj6 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj6;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                }
                            } else {
                                str4 = str13;
                                obj3 = obj4;
                                str14 = str12;
                                zContains = list2.contains(d40);
                                if (list2.contains(D40.P)) {
                                    String str21114 = c9036xd3.a;
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 8;
                                    objH4 = c5646kz1.w(c2378Ww0, str4, str21114, str14, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj7 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj7;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                } else {
                                    c8321uy1.R = c5646kz1;
                                    c8321uy1.S = obj3;
                                    c8321uy1.T = str11;
                                    c8321uy1.U = null;
                                    c8321uy1.V = null;
                                    c8321uy1.W = null;
                                    c8321uy1.X = null;
                                    c8321uy1.Y = null;
                                    c8321uy1.c0 = 9;
                                    objH4 = c5646kz1.k(c2378Ww0, str4, zContains, c8321uy1);
                                    if (objH4 == obj11) {
                                        return obj11;
                                    }
                                    c5646kz3 = c5646kz1;
                                    obj6 = obj3;
                                    str15 = str11;
                                    jSONObject3 = (JSONObject) objH4;
                                    obj10 = obj6;
                                    jSONObject2 = jSONObject3;
                                    if (str15.length() == 0) {
                                        obj9 = obj10;
                                    } else {
                                        c5646kz3.getClass();
                                        jSONObject2 = n(str15, jSONObject2);
                                        obj9 = obj10;
                                    }
                                    obj5 = obj9;
                                }
                            }
                            ((C0772Hk1) obj5).f(null);
                            return jSONObject2;
                        } catch (Throwable th3) {
                            th = th3;
                            obj11 = obj13;
                            ((C0772Hk1) obj11).f(null);
                            throw th;
                        }
                    case 7:
                        Object obj14 = (InterfaceC0460Ek1) c8321uy1.R;
                        Gg3.i(objH4);
                        obj8 = obj14;
                        jSONObject2 = (JSONObject) objH4;
                        obj9 = obj8;
                        obj5 = obj9;
                        ((C0772Hk1) obj5).f(null);
                        return jSONObject2;
                    case 8:
                        str15 = (String) c8321uy1.T;
                        Object obj15 = (InterfaceC0460Ek1) c8321uy1.S;
                        c5646kz3 = (C5646kz0) c8321uy1.R;
                        Gg3.i(objH4);
                        obj7 = obj15;
                        jSONObject3 = (JSONObject) objH4;
                        obj10 = obj7;
                        jSONObject2 = jSONObject3;
                        if (str15.length() == 0) {
                            obj9 = obj10;
                        } else {
                            c5646kz3.getClass();
                            jSONObject2 = n(str15, jSONObject2);
                            obj9 = obj10;
                        }
                        obj5 = obj9;
                        ((C0772Hk1) obj5).f(null);
                        return jSONObject2;
                    case 9:
                        str15 = (String) c8321uy1.T;
                        Object obj16 = (InterfaceC0460Ek1) c8321uy1.S;
                        c5646kz3 = (C5646kz0) c8321uy1.R;
                        Gg3.i(objH4);
                        obj6 = obj16;
                        jSONObject3 = (JSONObject) objH4;
                        obj10 = obj6;
                        jSONObject2 = jSONObject3;
                        if (str15.length() == 0) {
                            obj9 = obj10;
                        } else {
                            c5646kz3.getClass();
                            jSONObject2 = n(str15, jSONObject2);
                            obj9 = obj10;
                        }
                        obj5 = obj9;
                        ((C0772Hk1) obj5).f(null);
                        return jSONObject2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th4) {
                th = th4;
                obj11 = obj;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ef A[Catch: all -> 0x00e8, TryCatch #1 {all -> 0x00e8, blocks: (B:31:0x00b1, B:33:0x00cd, B:35:0x00d5, B:44:0x00ef, B:47:0x0115, B:49:0x0122, B:52:0x0129, B:54:0x012f), top: B:68:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0114  */
    /* JADX WARN: Code duplicated, block: B:60:0x0152 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:13:0x003d, B:58:0x014a, B:60:0x0152), top: B:66:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00ef, please report this as an issue */
    public final Object h(String str, String str2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C9661zy0 c9661zy0;
        C2296Wb2 c2296Wb2;
        C5646kz0 c5646kz0;
        String str3;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        C2296Wb2 c2296Wb3;
        C5646kz0 c5646kz1;
        String str4;
        String strOptString;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (interfaceC4174fU instanceof C9661zy0) {
            c9661zy0 = (C9661zy0) interfaceC4174fU;
            int i = c9661zy0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9661zy0.X = i - Integer.MIN_VALUE;
            } else {
                c9661zy0 = new C9661zy0(this, interfaceC4174fU);
            }
        } else {
            c9661zy0 = new C9661zy0(this, interfaceC4174fU);
        }
        Object obj = c9661zy0.V;
        XU xu = XU.O;
        int i2 = c9661zy0.X;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                if (AbstractC8011tn2.o(str)) {
                    JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kya banana hai wo to batao — thoda detail me.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                C2296Wb2 c2296Wb2C = C5910ly0.c(str2, C5910ly0.e);
                C5642ky0 c5642ky0 = C5642ky0.a;
                AbstractC5030if3.f(C5642ky0.b, null, 0, new C4840hy0(null, this.a.getApplicationContext(), false), 3);
                c9661zy0.R = this;
                c9661zy0.S = str;
                c9661zy0.T = c2296Wb2C;
                C0772Hk1 c0772Hk1 = this.g;
                c9661zy0.U = c0772Hk1;
                c9661zy0.X = 1;
                if (c0772Hk1.d(c9661zy0, null) == xu) {
                    return xu;
                }
                c2296Wb2 = c2296Wb2C;
                c5646kz0 = this;
                str3 = str;
                interfaceC0460Ek1 = c0772Hk1;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str4 = (String) c9661zy0.T;
                    interfaceC0460Ek2 = (InterfaceC0460Ek1) c9661zy0.S;
                    c5646kz1 = c9661zy0.R;
                    try {
                        Gg3.i(obj);
                        jSONObject2 = (JSONObject) obj;
                        if (jSONObject2.optBoolean("success")) {
                            c5646kz1.h = new C6714oy0(str4, jSONObject2.toString(), System.currentTimeMillis());
                        }
                        interfaceC0460Ek1 = interfaceC0460Ek2;
                        jSONObject = jSONObject2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        return jSONObject;
                    } catch (Throwable th) {
                        th = th;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        throw th;
                    }
                }
                interfaceC0460Ek1 = c9661zy0.U;
                c2296Wb2 = (C2296Wb2) c9661zy0.T;
                str3 = (String) c9661zy0.S;
                c5646kz0 = c9661zy0.R;
                Gg3.i(obj);
            }
            String str5 = c2296Wb2.a() + " | " + str3;
            C6714oy0 c6714oy0 = c5646kz0.h;
            if (c6714oy0 != null) {
                if (AbstractC2894ag3.b(c6714oy0.a, str5)) {
                    c2296Wb3 = c2296Wb2;
                    if (System.currentTimeMillis() - c6714oy0.c < 30000) {
                    }
                    if (c6714oy0 != null) {
                        JSONObject jSONObject3 = new JSONObject(c6714oy0.b);
                        boolean zOptBoolean = jSONObject3.optBoolean("success");
                        String str6 = "Ye photo abhi-abhi ban chuki hai, dobara nahi banayi. " + jSONObject3.optString("message");
                        strOptString = jSONObject3.optString("_reason");
                        if (AbstractC8011tn2.o(strOptString)) {
                            strOptString = null;
                        }
                        jSONObject = new JSONObject();
                        jSONObject.put("success", zOptBoolean);
                        jSONObject.put("message", str6);
                        if (strOptString != null && !AbstractC8011tn2.o(strOptString)) {
                            jSONObject.put("_reason", strOptString);
                        }
                    }
                    ((C0772Hk1) interfaceC0460Ek1).f(null);
                    return jSONObject;
                }
                c2296Wb3 = c2296Wb2;
                c6714oy0 = null;
                if (c6714oy0 != null) {
                    JSONObject jSONObject4 = new JSONObject(c6714oy0.b);
                    boolean zOptBoolean2 = jSONObject4.optBoolean("success");
                    String str7 = "Ye photo abhi-abhi ban chuki hai, dobara nahi banayi. " + jSONObject4.optString("message");
                    strOptString = jSONObject4.optString("_reason");
                    if (AbstractC8011tn2.o(strOptString)) {
                        strOptString = null;
                    }
                    jSONObject = new JSONObject();
                    jSONObject.put("success", zOptBoolean2);
                    jSONObject.put("message", str7);
                    if (strOptString != null) {
                        jSONObject.put("_reason", strOptString);
                    }
                }
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                return jSONObject;
            }
            c2296Wb3 = c2296Wb2;
            c9661zy0.R = c5646kz0;
            c9661zy0.S = interfaceC0460Ek1;
            c9661zy0.T = str5;
            c9661zy0.U = null;
            c9661zy0.X = 2;
            Object objI = c5646kz0.i(str3, c2296Wb3, c9661zy0);
            if (objI == xu) {
                return xu;
            }
            interfaceC0460Ek2 = interfaceC0460Ek1;
            c5646kz1 = c5646kz0;
            str4 = str5;
            obj = objI;
            jSONObject2 = (JSONObject) obj;
            if (jSONObject2.optBoolean("success")) {
                c5646kz1.h = new C6714oy0(str4, jSONObject2.toString(), System.currentTimeMillis());
            }
            interfaceC0460Ek1 = interfaceC0460Ek2;
            jSONObject = jSONObject2;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return jSONObject;
        } catch (Throwable th2) {
            th = th2;
            interfaceC0460Ek2 = interfaceC0460Ek1;
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:37:0x0103  */
    /* JADX WARN: Code duplicated, block: B:39:0x0109  */
    /* JADX WARN: Code duplicated, block: B:41:0x012f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0130  */
    /* JADX WARN: Code duplicated, block: B:44:0x0139  */
    /* JADX WARN: Code duplicated, block: B:53:0x0188 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0189  */
    /* JADX WARN: Code duplicated, block: B:58:0x0194  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object i(String str, C2296Wb2 c2296Wb2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C0099Ay0 c0099Ay0;
        String strE;
        C5646kz0 c5646kz0;
        C5646kz0 c5646kz1;
        String str2;
        String str3;
        AbstractC5370jx0 abstractC5370jx0;
        C5646kz0 c5646kz2;
        String str4;
        C7854tC2 c7854tC2;
        String strA;
        String str5;
        String str6;
        Object objU;
        String str7;
        String str8;
        String str9;
        C7854tC2 c7854tC3;
        String str10;
        int i;
        JSONObject jSONObjectR;
        JSONObject jSONObject;
        String str11 = str;
        C2296Wb2 c2296Wb3 = c2296Wb2;
        if (interfaceC4174fU instanceof C0099Ay0) {
            c0099Ay0 = (C0099Ay0) interfaceC4174fU;
            int i2 = c0099Ay0.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0099Ay0.Z = i2 - Integer.MIN_VALUE;
            } else {
                c0099Ay0 = new C0099Ay0(this, interfaceC4174fU);
            }
        } else {
            c0099Ay0 = new C0099Ay0(this, interfaceC4174fU);
        }
        Object objI = c0099Ay0.X;
        XU xu = XU.O;
        int i3 = c0099Ay0.Z;
        if (i3 == 0) {
            Gg3.i(objI);
            C6174mx0 c6174mx0 = this.b;
            strE = "";
            if (c6174mx0.m()) {
                c0099Ay0.R = this;
                c0099Ay0.S = str11;
                c0099Ay0.T = c2296Wb3;
                c0099Ay0.U = "";
                c0099Ay0.Z = 1;
                objI = C6174mx0.i(c6174mx0, str11, c2296Wb3, c0099Ay0);
                if (objI == xu) {
                    return xu;
                }
                c5646kz0 = this;
            } else {
                c5646kz0 = this;
            }
            c0099Ay0.R = c5646kz0;
            c0099Ay0.S = strE;
            c0099Ay0.T = null;
            c0099Ay0.U = null;
            c0099Ay0.Z = 4;
            objI = c5646kz0.v(str11, c2296Wb3, c0099Ay0);
            if (objI == xu) {
                return xu;
            }
            c5646kz1 = c5646kz0;
            str2 = strE;
            jSONObject = (JSONObject) objI;
            if (str2.length() == 0) {
                return jSONObject;
            }
            c5646kz1.getClass();
            return n(str2, jSONObject);
        }
        if (i3 != 1) {
            if (i3 == 2) {
                abstractC5370jx0 = (AbstractC5370jx0) c0099Ay0.U;
                c2296Wb3 = (C2296Wb2) c0099Ay0.T;
                str3 = c0099Ay0.S;
                c5646kz2 = (C5646kz0) c0099Ay0.R;
                Gg3.i(objI);
                str4 = (String) objI;
                if (str4 == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Image ban gayi thi par gallery me save nahi hui.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR.put("_reason", "error");
                    }
                    return jSONObjectR;
                }
                C6446ny0.a.b(str4, str3, c2296Wb3);
                c7854tC2 = C7854tC2.a;
                strA = c2296Wb3.a();
                str5 = ((C5102ix0) abstractC5370jx0).c;
                c0099Ay0.R = c7854tC2;
                str6 = c2296Wb3.b;
                c0099Ay0.S = str6;
                c0099Ay0.T = strA;
                c0099Ay0.U = str5;
                c0099Ay0.V = str4;
                c0099Ay0.W = 1;
                c0099Ay0.Z = 3;
                objU = c5646kz2.u(str4, c0099Ay0);
                if (objU == xu) {
                    return xu;
                }
                str7 = str5;
                str8 = str6;
                str9 = str4;
                objI = objU;
                c7854tC3 = c7854tC2;
                str10 = strA;
                i = 1;
            } else {
                if (i3 != 3) {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = c0099Ay0.S;
                    c5646kz1 = (C5646kz0) c0099Ay0.R;
                    Gg3.i(objI);
                    jSONObject = (JSONObject) objI;
                    if (str2.length() == 0) {
                        return jSONObject;
                    }
                    c5646kz1.getClass();
                    return n(str2, jSONObject);
                }
                i = c0099Ay0.W;
                str9 = c0099Ay0.V;
                str7 = (String) c0099Ay0.U;
                str10 = (String) c0099Ay0.T;
                str8 = c0099Ay0.S;
                c7854tC3 = (C7854tC2) c0099Ay0.R;
                Gg3.i(objI);
            }
            boolean z = i != 0;
            StringBuilder sbN = AbstractC0094Ax.n("Image ban gayi aur gallery me save ho gayi — ", str8, ", ", str10, " (");
            sbN.append(str7);
            sbN.append("). Path: ");
            sbN.append(str9);
            sbN.append(objI);
            return C7854tC2.c(c7854tC3, z, sbN.toString());
        }
        String str12 = (String) c0099Ay0.U;
        c2296Wb3 = (C2296Wb2) c0099Ay0.T;
        String str13 = c0099Ay0.S;
        C5646kz0 c5646kz3 = (C5646kz0) c0099Ay0.R;
        Gg3.i(objI);
        strE = str12;
        str11 = str13;
        c5646kz0 = c5646kz3;
        AbstractC5370jx0 abstractC5370jx1 = (AbstractC5370jx0) objI;
        if (!(abstractC5370jx1 instanceof C5102ix0)) {
            if (abstractC5370jx1 instanceof C4836hx0) {
                String str14 = ((C4836hx0) abstractC5370jx1).a;
                c5646kz0.getClass();
                strE = AbstractC6079mb1.e("Tumhari apni image key se nahi bani (", AbstractC5868ln2.p0(100, str14), ") - Settings → Optional → Image generation check kar lena.");
            }
            c0099Ay0.R = c5646kz0;
            c0099Ay0.S = strE;
            c0099Ay0.T = null;
            c0099Ay0.U = null;
            c0099Ay0.Z = 4;
            objI = c5646kz0.v(str11, c2296Wb3, c0099Ay0);
            if (objI == xu) {
                return xu;
            }
            c5646kz1 = c5646kz0;
            str2 = strE;
            jSONObject = (JSONObject) objI;
            if (str2.length() == 0) {
                return jSONObject;
            }
            c5646kz1.getClass();
            return n(str2, jSONObject);
        }
        C7246qx0 c7246qx0 = new C7246qx0(c2296Wb3.c, c2296Wb3.d, str11, c2296Wb3.b, "own_key");
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C0203By0 c0203By0 = new C0203By0(c5646kz0, str11, (C5102ix0) abstractC5370jx1, c7246qx0, null);
        c0099Ay0.R = c5646kz0;
        c0099Ay0.S = str11;
        c0099Ay0.T = c2296Wb3;
        c0099Ay0.U = abstractC5370jx1;
        c0099Ay0.Z = 2;
        Object objH = AbstractC5030if3.h(executorC8203uX, c0203By0, c0099Ay0);
        if (objH == xu) {
            return xu;
        }
        C5646kz0 c5646kz4 = c5646kz0;
        str3 = str11;
        abstractC5370jx0 = abstractC5370jx1;
        objI = objH;
        c5646kz2 = c5646kz4;
        str4 = (String) objI;
        if (str4 == null) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Image ban gayi thi par gallery me save nahi hui.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR.put("_reason", "error");
            }
            return jSONObjectR;
        }
        C6446ny0.a.b(str4, str3, c2296Wb3);
        c7854tC2 = C7854tC2.a;
        strA = c2296Wb3.a();
        str5 = ((C5102ix0) abstractC5370jx0).c;
        c0099Ay0.R = c7854tC2;
        str6 = c2296Wb3.b;
        c0099Ay0.S = str6;
        c0099Ay0.T = strA;
        c0099Ay0.U = str5;
        c0099Ay0.V = str4;
        c0099Ay0.W = 1;
        c0099Ay0.Z = 3;
        objU = c5646kz2.u(str4, c0099Ay0);
        if (objU == xu) {
            return xu;
        }
        str7 = str5;
        str8 = str6;
        str9 = str4;
        objI = objU;
        c7854tC3 = c7854tC2;
        str10 = strA;
        i = 1;
        if (i != 0) {
        }
        StringBuilder sbN2 = AbstractC0094Ax.n("Image ban gayi aur gallery me save ho gayi — ", str8, ", ", str10, " (");
        sbN2.append(str7);
        sbN2.append("). Path: ");
        sbN2.append(str9);
        sbN2.append(objI);
        return C7854tC2.c(c7854tC3, z, sbN2.toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0307Cy0 c0307Cy0;
        C5646kz0 c5646kz0;
        if (interfaceC4174fU instanceof C0307Cy0) {
            c0307Cy0 = (C0307Cy0) interfaceC4174fU;
            int i = c0307Cy0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0307Cy0.V = i - Integer.MIN_VALUE;
            } else {
                c0307Cy0 = new C0307Cy0(this, interfaceC4174fU);
            }
        } else {
            c0307Cy0 = new C0307Cy0(this, interfaceC4174fU);
        }
        Object objC = c0307Cy0.T;
        XU xu = XU.O;
        int i2 = c0307Cy0.V;
        if (i2 == 0) {
            Gg3.i(objC);
            C2517Yf c2517Yf = C2517Yf.a;
            c0307Cy0.R = this;
            c0307Cy0.S = str;
            c0307Cy0.V = 1;
            objC = c2517Yf.c(c0307Cy0, this.a, str);
            if (objC == xu) {
                return xu;
            }
            c5646kz0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c0307Cy0.S;
            c5646kz0 = c0307Cy0.R;
            Gg3.i(objC);
        }
        AbstractC1789Rf abstractC1789Rf = (AbstractC1789Rf) objC;
        if (abstractC1789Rf instanceof C1685Qf) {
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(((C1685Qf) abstractC1789Rf).a, " app me image banane ko bhej diya — wahi pe ban rahi hai (free). Ban jaaye to wahan se save ya share kar lena. Ye Maya ki gallery me nahi aayegi."), true);
        }
        if (AbstractC2894ag3.b(abstractC1789Rf, C1166Lf.a)) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", (c5646kz0.b.m() ? "Is phone pe Gemini ya ChatGPT app bhi nahi hai. " : "Is phone pe Gemini ya ChatGPT app nahi hai, aur image ki koi key bhi nahi. ").concat("Play Store se Gemini app (free) install karo, ya Settings → Optional → Image generation me apni OpenAI / Gemini / Grok key daalo. Photo NAHI bani."), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "needs_input");
            return jSONObjectR;
        }
        if (abstractC1789Rf instanceof C1062Kf) {
            String str2 = ((C1062Kf) abstractC1789Rf).a;
            C2517Yf c2517Yf2 = C2517Yf.a;
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str2, " app khol diya, par Maya ki Accessibility band hai isliye likh nahi paayi. Wahan khud likho: \"", AbstractC1329Mu.h("Create an image: ", AbstractC5868ln2.s0(str).toString()), "\" - ya Accessibility on karo."), false);
            if (AbstractC8011tn2.o("needs_permission")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "needs_permission");
            return jSONObjectR2;
        }
        if (abstractC1789Rf instanceof C1477Of) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(((C1477Of) abstractC1789Rf).a, " app khul nahi paaya — ek baar khud khol ke dobara bolo. Photo NAHI bani."), false);
            if (AbstractC8011tn2.o("blocked_by_os")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "blocked_by_os");
            return jSONObjectR3;
        }
        if (abstractC1789Rf instanceof C1373Nf) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(((C1373Nf) abstractC1789Rf).a, " app ne request nahi li — app nahi khula. Ek baar khud khol ke dobara bolo. Photo NAHI bani."), false);
            if (AbstractC8011tn2.o("blocked_by_os")) {
                return jSONObjectR4;
            }
            jSONObjectR4.put("_reason", "blocked_by_os");
            return jSONObjectR4;
        }
        if (abstractC1789Rf instanceof C1269Mf) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(((C1269Mf) abstractC1789Rf).a, " app khula par message box nahi mila (shayad login ya koi popup hai). Photo NAHI bani. Wahan dekh lo, phir dobara bolo."), false);
            if (AbstractC8011tn2.o("not_found")) {
                return jSONObjectR5;
            }
            jSONObjectR5.put("_reason", "not_found");
            return jSONObjectR5;
        }
        if (!(abstractC1789Rf instanceof C1581Pf)) {
            throw new C6288nN();
        }
        JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(((C1581Pf) abstractC1789Rf).a, " me likh diya par Send button nahi mila, isliye photo abhi NAHI ban rahi — user ko bolo wahan khud Send daba de."), false);
        if (AbstractC8011tn2.o("not_found")) {
            return jSONObjectR6;
        }
        jSONObjectR6.put("_reason", "not_found");
        return jSONObjectR6;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(C2378Ww0 c2378Ww0, String str, boolean z, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0411Dy0 c0411Dy0;
        if (interfaceC4174fU instanceof C0411Dy0) {
            c0411Dy0 = (C0411Dy0) interfaceC4174fU;
            int i = c0411Dy0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0411Dy0.V = i - Integer.MIN_VALUE;
            } else {
                c0411Dy0 = new C0411Dy0(this, interfaceC4174fU);
            }
        } else {
            c0411Dy0 = new C0411Dy0(this, interfaceC4174fU);
        }
        Object objA = c0411Dy0.T;
        XU xu = XU.O;
        int i2 = c0411Dy0.V;
        if (i2 == 0) {
            Gg3.i(objA);
            C2517Yf c2517Yf = C2517Yf.a;
            byte[] bArr = c2378Ww0.a;
            c0411Dy0.R = str;
            c0411Dy0.S = z;
            c0411Dy0.V = 1;
            objA = c2517Yf.a(c0411Dy0, this.a, str, bArr);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c0411Dy0.S;
            str = c0411Dy0.R;
            Gg3.i(objA);
        }
        AbstractC1789Rf abstractC1789Rf = (AbstractC1789Rf) objA;
        if (abstractC1789Rf instanceof C1685Qf) {
            String str2 = ((C1685Qf) abstractC1789Rf).a;
            return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str2, " app me photo aur edit ki baat bhej di — edit wahin ban raha hai (free). Ban jaaye to wahan se save ya share kar lena. Ye Maya ki gallery me NAHI aayega, isliye 'edit ho gayi' MAT bolo: bolo ki ", str2, " app me bhej di hai, result wahin dikhega."), true);
        }
        if (AbstractC2894ag3.b(abstractC1789Rf, C1166Lf.a)) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Is phone pe Gemini ya ChatGPT app nahi hai", z ? ", aur apni image key se bhi nahi hui. " : ", aur image ki koi apni key bhi nahi. ", "Teen raaste hain, user ko batao: Play Store se Gemini app (free) install karo; ya Pro Max lo (photo meri apni service pe edit hoti hai, seedhi gallery me); ya Settings → Optional → Image generation me Gemini image key daalo. Photo edit NAHI hui."), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "needs_input");
            return jSONObjectR;
        }
        if (abstractC1789Rf instanceof C1373Nf) {
            String str3 = ((C1373Nf) abstractC1789Rf).a;
            C2517Yf c2517Yf2 = C2517Yf.a;
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str3, " app is phone pe photo share nahi leta, isliye photo attach nahi kar paayi aur app nahi khola. User wahan khud photo attach karke ye likhe: \"", AbstractC6079mb1.e("Edit this photo: ", AbstractC5868ln2.s0(str).toString(), ". Keep the same person, face, pose and framing; change only what is asked."), "\". Edit NAHI hua."), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "needs_input");
            return jSONObjectR2;
        }
        if (abstractC1789Rf instanceof C1062Kf) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(((C1062Kf) abstractC1789Rf).a, " app me photo aur edit ki baat bhej di, par Maya ki Accessibility band hai isliye Send nahi daba paayi — wahan khud Send dabao (ya Accessibility on karo). Edit abhi NAHI hua."), false);
            if (AbstractC8011tn2.o("needs_permission")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "needs_permission");
            return jSONObjectR3;
        }
        if (abstractC1789Rf instanceof C1477Of) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(((C1477Of) abstractC1789Rf).a, " app photo ke saath khul nahi paaya — ek baar khud khol ke dobara bolo. Edit NAHI hua."), false);
            if (AbstractC8011tn2.o("blocked_by_os")) {
                return jSONObjectR4;
            }
            jSONObjectR4.put("_reason", "blocked_by_os");
            return jSONObjectR4;
        }
        if (abstractC1789Rf instanceof C1269Mf) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(((C1269Mf) abstractC1789Rf).a, " app khula (photo ke saath) par message box nahi mila (shayad login ya koi popup hai). Wahan dekh lo, phir dobara bolo. Edit NAHI hua."), false);
            if (AbstractC8011tn2.o("not_found")) {
                return jSONObjectR5;
            }
            jSONObjectR5.put("_reason", "not_found");
            return jSONObjectR5;
        }
        if (!(abstractC1789Rf instanceof C1581Pf)) {
            throw new C6288nN();
        }
        JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(((C1581Pf) abstractC1789Rf).a, " me photo aur edit ki baat likh di par Send button nahi mila, isliye edit abhi NAHI hua — wahan khud Send daba do."), false);
        if (AbstractC8011tn2.o("not_found")) {
            return jSONObjectR6;
        }
        jSONObjectR6.put("_reason", "not_found");
        return jSONObjectR6;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0069 A[PHI: r11
  0x0069: PHI (r11v8 java.lang.Object) = (r11v5 java.lang.Object), (r11v1 java.lang.Object) binds: [B:25:0x0066, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C0515Ey0 c0515Ey0;
        C5646kz0 c5646kz0;
        if (interfaceC4174fU instanceof C0515Ey0) {
            c0515Ey0 = (C0515Ey0) interfaceC4174fU;
            int i = c0515Ey0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0515Ey0.U = i - Integer.MIN_VALUE;
            } else {
                c0515Ey0 = new C0515Ey0(this, interfaceC4174fU);
            }
        } else {
            c0515Ey0 = new C0515Ey0(this, interfaceC4174fU);
        }
        Object objW = c0515Ey0.S;
        XU xu = XU.O;
        int i2 = c0515Ey0.U;
        if (i2 != 0) {
            if (i2 == 1) {
                c5646kz0 = c0515Ey0.R;
                Gg3.i(objW);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objW);
            }
            return objW;
        }
        Gg3.i(objW);
        C7082qK1 c7082qK1 = C8770wd3.a0;
        if (c7082qK1 != null) {
            long j = c7082qK1.d;
            c0515Ey0.R = this;
            c0515Ey0.U = 1;
            objW = Rg3.w("generate_image", j, 0L, c0515Ey0, 28);
            if (objW == xu) {
                return xu;
            }
            c5646kz0 = this;
        } else {
            c5646kz0 = this;
        }
        c0515Ey0.R = null;
        c0515Ey0.U = 2;
        objW = c5646kz0.q(c0515Ey0);
        if (objW == xu) {
            return xu;
        }
        return objW;
        ((Boolean) objW).getClass();
        c0515Ey0.R = null;
        c0515Ey0.U = 2;
        objW = c5646kz0.q(c0515Ey0);
        if (objW == xu) {
            return xu;
        }
        return objW;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0120  */
    /* JADX WARN: Code duplicated, block: B:39:0x012e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0132  */
    /* JADX WARN: Code duplicated, block: B:43:0x0187 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x018c  */
    /* JADX WARN: Code duplicated, block: B:49:0x019e  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:66:0x0201  */
    /* JADX WARN: Code duplicated, block: B:67:0x0203  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x01c4, please report this as an issue */
    public final Object p(C7082qK1 c7082qK1, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0619Fy0 c0619Fy0;
        C2296Wb2 c2296Wb2C;
        String strF;
        C5646kz0 c5646kz0;
        String str;
        C5646kz0 c5646kz1;
        C7082qK1 c7082qK2;
        AbstractC5506kS1 abstractC5506kS1;
        byte[] bArr;
        Integer num;
        JSONObject jSONObjectR;
        String str2;
        C5774lS1 c5774lS1;
        Integer num2;
        String str3;
        C7854tC2 c7854tC2;
        String strA;
        String str4;
        boolean z;
        Object objU;
        String str5;
        String str6;
        C7854tC2 c7854tC3;
        String str7;
        int i;
        int i2;
        JSONObject jSONObjectR2;
        boolean z2;
        C7082qK1 c7082qK3 = c7082qK1;
        if (interfaceC4174fU instanceof C0619Fy0) {
            c0619Fy0 = (C0619Fy0) interfaceC4174fU;
            int i3 = c0619Fy0.Z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0619Fy0.Z = i3 - Integer.MIN_VALUE;
            } else {
                c0619Fy0 = new C0619Fy0(this, interfaceC4174fU);
            }
        } else {
            c0619Fy0 = new C0619Fy0(this, interfaceC4174fU);
        }
        Object objH = c0619Fy0.X;
        XU xu = XU.O;
        int i4 = c0619Fy0.Z;
        if (i4 != 0) {
            if (i4 == 1) {
                String str8 = (String) c0619Fy0.U;
                c2296Wb2C = (C2296Wb2) c0619Fy0.T;
                C7082qK1 c7082qK4 = (C7082qK1) c0619Fy0.S;
                c5646kz0 = (C5646kz0) c0619Fy0.R;
                Gg3.i(objH);
                strF = str8;
                c7082qK3 = c7082qK4;
            } else if (i4 == 2) {
                abstractC5506kS1 = (AbstractC5506kS1) c0619Fy0.V;
                String str9 = (String) c0619Fy0.U;
                C2296Wb2 c2296Wb2 = (C2296Wb2) c0619Fy0.T;
                C7082qK1 c7082qK5 = (C7082qK1) c0619Fy0.S;
                C5646kz0 c5646kz2 = (C5646kz0) c0619Fy0.R;
                Gg3.i(objH);
                str = str9;
                c2296Wb2C = c2296Wb2;
                c5646kz1 = c5646kz2;
                c7082qK2 = c7082qK5;
                bArr = (byte[]) objH;
                if (bArr == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Premium photo ka jawab tasveer nahi tha. Photo NAHI bani.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR.put("_reason", "error");
                    }
                    return jSONObjectR;
                }
                C4168fS1 c4168fS1 = (C4168fS1) abstractC5506kS1;
                C7246qx0 c7246qx0 = new C7246qx0(c7082qK2.a, c2296Wb2C.b, c2296Wb2C.c, c2296Wb2C.d, "relay", c4168fS1.d, str, c4168fS1.e);
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C0931Iy0 c0931Iy0 = new C0931Iy0(c5646kz1, c7082qK2, bArr, c7246qx0, null);
                c0619Fy0.R = c5646kz1;
                c0619Fy0.S = c7082qK2;
                c0619Fy0.T = c2296Wb2C;
                c0619Fy0.U = abstractC5506kS1;
                num = null;
                c0619Fy0.V = null;
                c0619Fy0.Z = 3;
                objH = AbstractC5030if3.h(executorC8203uX, c0931Iy0, c0619Fy0);
                if (objH == xu) {
                    return xu;
                }
                str2 = (String) objH;
                if (str2 == null) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Premium photo ban gayi thi par gallery me save nahi hui. Wo 7 din tak menu ke 'Meri photos' me milegi.", false);
                    if (!AbstractC8011tn2.o(r9)) {
                        jSONObjectR2.put("_reason", "error");
                    }
                    return jSONObjectR2;
                }
                C6446ny0.a.b(str2, c7082qK2.a, c2296Wb2C);
                c5774lS1 = ((C4168fS1) abstractC5506kS1).c;
                if (c5774lS1 != null) {
                    i2 = c5774lS1.d - c5774lS1.c;
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    num2 = new Integer(i2);
                } else {
                    num2 = num;
                }
                if (num2 != null) {
                    str3 = " Is hafte " + num2 + " premium photo bachi hain.";
                } else {
                    str3 = "";
                }
                c7854tC2 = C7854tC2.a;
                strA = c2296Wb2C.a();
                c0619Fy0.R = c7854tC2;
                str4 = c2296Wb2C.b;
                c0619Fy0.S = str4;
                c0619Fy0.T = strA;
                c0619Fy0.U = str2;
                c0619Fy0.V = str3;
                z = true;
                c0619Fy0.W = 1;
                c0619Fy0.Z = 4;
                objU = c5646kz1.u(str2, c0619Fy0);
                if (objU == xu) {
                    return xu;
                }
                str5 = str2;
                objH = objU;
                str6 = str3;
                c7854tC3 = c7854tC2;
                str7 = strA;
                i = 1;
            } else if (i4 == 3) {
                abstractC5506kS1 = (AbstractC5506kS1) c0619Fy0.U;
                c2296Wb2C = (C2296Wb2) c0619Fy0.T;
                c7082qK2 = (C7082qK1) c0619Fy0.S;
                c5646kz1 = (C5646kz0) c0619Fy0.R;
                Gg3.i(objH);
                num = null;
                str2 = (String) objH;
                if (str2 == null) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Premium photo ban gayi thi par gallery me save nahi hui. Wo 7 din tak menu ke 'Meri photos' me milegi.", false);
                    if (!AbstractC8011tn2.o(r9)) {
                        jSONObjectR2.put("_reason", "error");
                    }
                    return jSONObjectR2;
                }
                C6446ny0.a.b(str2, c7082qK2.a, c2296Wb2C);
                c5774lS1 = ((C4168fS1) abstractC5506kS1).c;
                if (c5774lS1 != null) {
                    i2 = c5774lS1.d - c5774lS1.c;
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    num2 = new Integer(i2);
                } else {
                    num2 = num;
                }
                if (num2 != null) {
                    str3 = " Is hafte " + num2 + " premium photo bachi hain.";
                } else {
                    str3 = "";
                }
                c7854tC2 = C7854tC2.a;
                strA = c2296Wb2C.a();
                c0619Fy0.R = c7854tC2;
                str4 = c2296Wb2C.b;
                c0619Fy0.S = str4;
                c0619Fy0.T = strA;
                c0619Fy0.U = str2;
                c0619Fy0.V = str3;
                z = true;
                c0619Fy0.W = 1;
                c0619Fy0.Z = 4;
                objU = c5646kz1.u(str2, c0619Fy0);
                if (objU == xu) {
                    return xu;
                }
                str5 = str2;
                objH = objU;
                str6 = str3;
                c7854tC3 = c7854tC2;
                str7 = strA;
                i = 1;
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = c0619Fy0.W;
                str6 = (String) c0619Fy0.V;
                str5 = (String) c0619Fy0.U;
                str7 = (String) c0619Fy0.T;
                str4 = (String) c0619Fy0.S;
                c7854tC3 = (C7854tC2) c0619Fy0.R;
                Gg3.i(objH);
                z = true;
            }
            if (i != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            StringBuilder sbN = AbstractC0094Ax.n("Premium photo ban gayi aur gallery me save ho gayi - ", str4, ", ", str7, ". Path: ");
            sbN.append(str5);
            sbN.append(".");
            sbN.append(str6);
            sbN.append(objH);
            return C7854tC2.c(c7854tC3, z2, sbN.toString());
        }
        Gg3.i(objH);
        C2296Wb2 c2296Wb3 = C5910ly0.a;
        c2296Wb2C = C5910ly0.c(c7082qK3.b, C5910ly0.e);
        String strA2 = AbstractC6310nS1.a(c2296Wb2C);
        C0432Ed1 c0432Ed1 = C8648wA0.a;
        strF = C8648wA0.a() ? AbstractC9121xx0.f() : "";
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C0827Hy0 c0827Hy0 = new C0827Hy0(c7082qK3, strA2, strF, null);
        c0619Fy0.R = this;
        c0619Fy0.S = c7082qK3;
        c0619Fy0.T = c2296Wb2C;
        c0619Fy0.U = strF;
        c0619Fy0.Z = 1;
        objH = AbstractC5030if3.h(executorC8203uX2, c0827Hy0, c0619Fy0);
        if (objH == xu) {
            return xu;
        }
        c5646kz0 = this;
        AbstractC5506kS1 abstractC5506kS2 = (AbstractC5506kS1) objH;
        if (!(abstractC5506kS2 instanceof C4168fS1)) {
            if (abstractC5506kS2 instanceof C4436gS1) {
                JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Premium tareeke se bhi ye photo mana ho gayi. Photo NAHI bani, aur limit nahi kati. Dobara mat bhejo; alag idea suggest karo.", false);
                if (AbstractC8011tn2.o("blocked_by_policy")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "blocked_by_policy");
                return jSONObjectR3;
            }
            if (abstractC5506kS2 instanceof C3098bS1 ? true : abstractC5506kS2 instanceof C3365cS1 ? true : abstractC5506kS2 instanceof C4972iS1) {
                JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Premium photos ki limit abhi khatam hai. Photo NAHI bani.", false);
                if (AbstractC8011tn2.o("blocked_by_policy")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "blocked_by_policy");
                return jSONObjectR4;
            }
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Premium photo abhi nahi ban payi (server ki taraf se dikkat). Photo NAHI bani, limit nahi kati. Thodi der me phir try kar sakte hain.", false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR5;
            }
            jSONObjectR5.put("_reason", "error");
            return jSONObjectR5;
        }
        AX ax = AbstractC5651l00.a;
        C0723Gy0 c0723Gy0 = new C0723Gy0((C4168fS1) abstractC5506kS2, c2296Wb2C, null);
        c0619Fy0.R = c5646kz0;
        c0619Fy0.S = c7082qK3;
        c0619Fy0.T = c2296Wb2C;
        c0619Fy0.U = strF;
        c0619Fy0.V = abstractC5506kS2;
        c0619Fy0.Z = 2;
        Object objH2 = AbstractC5030if3.h(ax, c0723Gy0, c0619Fy0);
        if (objH2 == xu) {
            return xu;
        }
        str = strF;
        c5646kz1 = c5646kz0;
        c7082qK2 = c7082qK3;
        abstractC5506kS1 = abstractC5506kS2;
        objH = objH2;
        bArr = (byte[]) objH;
        if (bArr == null) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Premium photo ka jawab tasveer nahi tha. Photo NAHI bani.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR.put("_reason", "error");
            }
            return jSONObjectR;
        }
        C4168fS1 c4168fS2 = (C4168fS1) abstractC5506kS1;
        C7246qx0 c7246qx1 = new C7246qx0(c7082qK2.a, c2296Wb2C.b, c2296Wb2C.c, c2296Wb2C.d, "relay", c4168fS2.d, str, c4168fS2.e);
        ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
        C0931Iy0 c0931Iy1 = new C0931Iy0(c5646kz1, c7082qK2, bArr, c7246qx1, null);
        c0619Fy0.R = c5646kz1;
        c0619Fy0.S = c7082qK2;
        c0619Fy0.T = c2296Wb2C;
        c0619Fy0.U = abstractC5506kS1;
        num = null;
        c0619Fy0.V = null;
        c0619Fy0.Z = 3;
        objH = AbstractC5030if3.h(executorC8203uX3, c0931Iy1, c0619Fy0);
        if (objH == xu) {
            return xu;
        }
        str2 = (String) objH;
        if (str2 == null) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Premium photo ban gayi thi par gallery me save nahi hui. Wo 7 din tak menu ke 'Meri photos' me milegi.", false);
            if (!AbstractC8011tn2.o(r9)) {
                jSONObjectR2.put("_reason", "error");
            }
            return jSONObjectR2;
        }
        C6446ny0.a.b(str2, c7082qK2.a, c2296Wb2C);
        c5774lS1 = ((C4168fS1) abstractC5506kS1).c;
        if (c5774lS1 != null) {
            i2 = c5774lS1.d - c5774lS1.c;
            if (i2 < 0) {
                i2 = 0;
            }
            num2 = new Integer(i2);
        } else {
            num2 = num;
        }
        if (num2 != null) {
            str3 = " Is hafte " + num2 + " premium photo bachi hain.";
        } else {
            str3 = "";
        }
        c7854tC2 = C7854tC2.a;
        strA = c2296Wb2C.a();
        c0619Fy0.R = c7854tC2;
        str4 = c2296Wb2C.b;
        c0619Fy0.S = str4;
        c0619Fy0.T = strA;
        c0619Fy0.U = str2;
        c0619Fy0.V = str3;
        z = true;
        c0619Fy0.W = 1;
        c0619Fy0.Z = 4;
        objU = c5646kz1.u(str2, c0619Fy0);
        if (objU == xu) {
            return xu;
        }
        str5 = str2;
        objH = objU;
        str6 = str3;
        c7854tC3 = c7854tC2;
        str7 = strA;
        i = 1;
        if (i != 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        StringBuilder sbN2 = AbstractC0094Ax.n("Premium photo ban gayi aur gallery me save ho gayi - ", str4, ", ", str7, ". Path: ");
        sbN2.append(str5);
        sbN2.append(".");
        sbN2.append(str6);
        sbN2.append(objH);
        return C7854tC2.c(c7854tC3, z2, sbN2.toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C1035Jy0 c1035Jy0;
        C5646kz0 c5646kz0;
        C0772Hk1 c0772Hk1;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Throwable th;
        JSONObject jSONObject;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        if (interfaceC4174fU instanceof C1035Jy0) {
            c1035Jy0 = (C1035Jy0) interfaceC4174fU;
            int i = c1035Jy0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1035Jy0.V = i - Integer.MIN_VALUE;
            } else {
                c1035Jy0 = new C1035Jy0(this, interfaceC4174fU);
            }
        } else {
            c1035Jy0 = new C1035Jy0(this, interfaceC4174fU);
        }
        Object obj = c1035Jy0.T;
        XU xu = XU.O;
        int i2 = c1035Jy0.V;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                c1035Jy0.R = this;
                C0772Hk1 c0772Hk2 = this.g;
                c1035Jy0.S = c0772Hk2;
                c1035Jy0.V = 1;
                if (c0772Hk2.d(c1035Jy0, null) == xu) {
                    return xu;
                }
                c5646kz0 = this;
                c0772Hk1 = c0772Hk2;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) c1035Jy0.R;
                    try {
                        Gg3.i(obj);
                        interfaceC0460Ek1 = interfaceC0460Ek1;
                        jSONObject = (JSONObject) obj;
                        interfaceC0460Ek2 = interfaceC0460Ek1;
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return jSONObject;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                        throw th;
                    }
                }
                C0772Hk1 c0772Hk3 = c1035Jy0.S;
                c5646kz0 = (C5646kz0) c1035Jy0.R;
                Gg3.i(obj);
                c0772Hk1 = c0772Hk3;
            }
            Ve3 ve3E0 = C8770wd3.Z.e0(System.currentTimeMillis(), C4133fJ2.b.get());
            if (ve3E0.equals(C7885tK1.a)) {
                jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("message", "Premium ka koi offer abhi khula nahi hai. premium=true sirf tab, jab photo ke result ne premium offer kiya ho aur user ne haan bola ho. Normal generate_image bulao.");
                if (AbstractC8011tn2.o("blocked_by_policy")) {
                    interfaceC0460Ek2 = c0772Hk1;
                } else {
                    jSONObject.put("_reason", "blocked_by_policy");
                    interfaceC0460Ek2 = c0772Hk1;
                }
            } else if (ve3E0.equals(C7349rK1.a)) {
                jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("message", "Premium wala offer purana ho gaya. Photo NAHI bani. User chahe to normal generate_image se phir try karo.");
                if (AbstractC8011tn2.o("blocked_by_policy")) {
                    interfaceC0460Ek2 = c0772Hk1;
                } else {
                    jSONObject.put("_reason", "blocked_by_policy");
                    interfaceC0460Ek2 = c0772Hk1;
                }
            } else if (ve3E0.equals(C8153uK1.a)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", false);
                jSONObject2.put("message", "User ki haan abhi tak nahi aayi. Premium photo ki baat (unki limit se 1 kategi) unse pooch chuki ho to dobara mat poocho, bas jawab ka intezaar karo; nahi poocha to ab POOCHO. Photo NAHI bani.");
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObject2.put("_reason", "needs_input");
                }
                jSONObject = jSONObject2;
                interfaceC0460Ek2 = c0772Hk1;
            } else {
                if (!(ve3E0 instanceof C7617sK1)) {
                    throw new C6288nN();
                }
                C7082qK1 c7082qK1 = ((C7617sK1) ve3E0).a;
                c1035Jy0.R = c0772Hk1;
                c1035Jy0.S = null;
                c1035Jy0.V = 2;
                Object objP = c5646kz0.p(c7082qK1, c1035Jy0);
                if (objP == xu) {
                    return xu;
                }
                interfaceC0460Ek1 = c0772Hk1;
                obj = objP;
                jSONObject = (JSONObject) obj;
                interfaceC0460Ek2 = interfaceC0460Ek1;
            }
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return jSONObject;
        } catch (Throwable th3) {
            interfaceC0460Ek1 = c0772Hk1;
            th = th3;
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            throw th;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:53:0x0104  */
    /* JADX WARN: Code duplicated, block: B:54:0x0107  */
    /* JADX WARN: Code duplicated, block: B:77:0x019e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x019f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b1  */
    public final Object r(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C1139Ky0 c1139Ky0;
        String strI;
        C2296Wb2 c2296Wb2C;
        Object next;
        FN1 fn1;
        C5646kz0 c5646kz0;
        JSONObject jSONObject2;
        FN1 fn2;
        C2296Wb2 c2296Wb2;
        String str;
        String strE;
        JSONObject jSONObject3;
        C5646kz0 c5646kz1;
        FN1 fn3;
        byte[] bArr;
        Object objH;
        C2296Wb2 c2296Wb3;
        String str2;
        String str3;
        if (interfaceC4174fU instanceof C1139Ky0) {
            c1139Ky0 = (C1139Ky0) interfaceC4174fU;
            int i = c1139Ky0.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1139Ky0.Z = i - Integer.MIN_VALUE;
            } else {
                c1139Ky0 = new C1139Ky0(this, interfaceC4174fU);
            }
        } else {
            c1139Ky0 = new C1139Ky0(this, interfaceC4174fU);
        }
        Object objI = c1139Ky0.X;
        XU xu = XU.O;
        int i2 = c1139Ky0.Z;
        if (i2 != 0) {
            if (i2 == 1) {
                strE = c1139Ky0.W;
                fn1 = c1139Ky0.V;
                c2296Wb2C = c1139Ky0.U;
                strI = c1139Ky0.T;
                jSONObject3 = (JSONObject) c1139Ky0.S;
                c5646kz1 = (C5646kz0) c1139Ky0.R;
                Gg3.i(objI);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                strE = c1139Ky0.T;
                c2296Wb3 = (C2296Wb2) c1139Ky0.S;
                str2 = (String) c1139Ky0.R;
                Gg3.i(objI);
            }
            str3 = (String) objI;
            if (str3 == null) {
                return AbstractC0094Ax.r("success", "message", "Poster ban gaya tha par gallery me save nahi hua.", false);
            }
            C6446ny0.a.b(str3, "quote: ".concat(AbstractC5868ln2.p0(60, str2)), c2296Wb3);
            String strA = c2296Wb3.a();
            StringBuilder sb = new StringBuilder("Quote poster ready — ");
            AbstractC0707Gu0.p(sb, c2296Wb3.b, ", ", strA, strE);
            return AbstractC0094Ax.r("success", "message", NK.h(sb, ". Path: ", str3), true);
        }
        strI = AbstractC7896tN0.i(objI, jSONObject, "quote");
        if (AbstractC8011tn2.o(strI)) {
            return AbstractC0094Ax.r("success", "message", "Quote ka text to do — kya likhna hai?", false);
        }
        C2296Wb2 c2296Wb4 = C5910ly0.a;
        c2296Wb2C = C5910ly0.c(AbstractC0094Ax.j("size", jSONObject), C5910ly0.b);
        C0715Gw0 c0715Gw0 = FN1.P;
        String strOptString = jSONObject.optString("style");
        c0715Gw0.getClass();
        String lowerCase = AbstractC5868ln2.s0(strOptString).toString().toLowerCase(Locale.ROOT);
        Iterator it = FN1.U.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((FN1) next).O, lowerCase));
        FN1 fn4 = (FN1) next;
        if (fn4 == null) {
            switch (lowerCase) {
                case "bright":
                    fn3 = FN1.LIGHT;
                    break;
                case "text_only":
                case "plain":
                case "solid":
                    fn3 = FN1.GRADIENT;
                    break;
                case "white":
                    fn3 = FN1.LIGHT;
                    break;
                case "no_image":
                case "minimal":
                    fn3 = FN1.GRADIENT;
                    break;
                default:
                    fn3 = FN1.DARK;
                    break;
            }
            fn1 = fn3;
        } else {
            fn1 = fn4;
        }
        String strJ = AbstractC0094Ax.j("background", jSONObject);
        if (AbstractC8011tn2.o(strJ) || fn1 == FN1.GRADIENT) {
            c5646kz0 = this;
            jSONObject2 = jSONObject;
            fn2 = fn1;
            c2296Wb2 = c2296Wb2C;
            str = strI;
            strE = "";
        } else {
            c1139Ky0.R = this;
            c1139Ky0.S = jSONObject;
            c1139Ky0.T = strI;
            c1139Ky0.U = c2296Wb2C;
            c1139Ky0.V = fn1;
            c1139Ky0.W = "";
            c1139Ky0.Z = 1;
            objI = C6174mx0.i(this.b, strJ, c2296Wb2C, c1139Ky0);
            if (objI == xu) {
                return xu;
            }
            jSONObject3 = jSONObject;
            strE = "";
            c5646kz1 = this;
        }
        bArr = null;
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C1242Ly0 c1242Ly0 = new C1242Ly0(bArr, c5646kz0, str, jSONObject2, fn2, c2296Wb2, null);
        c1139Ky0.R = str;
        c1139Ky0.S = c2296Wb2;
        c1139Ky0.T = strE;
        c1139Ky0.U = null;
        c1139Ky0.V = null;
        c1139Ky0.W = null;
        c1139Ky0.Z = 2;
        objH = AbstractC5030if3.h(executorC8203uX, c1242Ly0, c1139Ky0);
        if (objH == xu) {
            return xu;
        }
        c2296Wb3 = c2296Wb2;
        str2 = str;
        objI = objH;
        str3 = (String) objI;
        if (str3 == null) {
            return AbstractC0094Ax.r("success", "message", "Poster ban gaya tha par gallery me save nahi hua.", false);
        }
        C6446ny0.a.b(str3, "quote: ".concat(AbstractC5868ln2.p0(60, str2)), c2296Wb3);
        String strA2 = c2296Wb3.a();
        StringBuilder sb2 = new StringBuilder("Quote poster ready — ");
        AbstractC0707Gu0.p(sb2, c2296Wb3.b, ", ", strA2, strE);
        return AbstractC0094Ax.r("success", "message", NK.h(sb2, ". Path: ", str3), true);
        AbstractC5370jx0 abstractC5370jx0 = (AbstractC5370jx0) objI;
        if (abstractC5370jx0 instanceof C5102ix0) {
            fn2 = fn1;
            c2296Wb2 = c2296Wb2C;
            jSONObject2 = jSONObject3;
            c5646kz0 = c5646kz1;
            String str4 = strI;
            bArr = ((C5102ix0) abstractC5370jx0).a;
            str = str4;
        } else {
            if (!(abstractC5370jx0 instanceof C4836hx0)) {
                throw new C6288nN();
            }
            strE = AbstractC6079mb1.e(" (background nahi bana — ", AbstractC5868ln2.p0(80, ((C4836hx0) abstractC5370jx0).a), ", plain gradient laga diya)");
            fn2 = fn1;
            c2296Wb2 = c2296Wb2C;
            str = strI;
            jSONObject2 = jSONObject3;
            c5646kz0 = c5646kz1;
            bArr = null;
        }
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C1242Ly0 c1242Ly1 = new C1242Ly0(bArr, c5646kz0, str, jSONObject2, fn2, c2296Wb2, null);
        c1139Ky0.R = str;
        c1139Ky0.S = c2296Wb2;
        c1139Ky0.T = strE;
        c1139Ky0.U = null;
        c1139Ky0.V = null;
        c1139Ky0.W = null;
        c1139Ky0.Z = 2;
        objH = AbstractC5030if3.h(executorC8203uX2, c1242Ly1, c1139Ky0);
        if (objH == xu) {
            return xu;
        }
        c2296Wb3 = c2296Wb2;
        str2 = str;
        objI = objH;
        str3 = (String) objI;
        if (str3 == null) {
            return AbstractC0094Ax.r("success", "message", "Poster ban gaya tha par gallery me save nahi hua.", false);
        }
        C6446ny0.a.b(str3, "quote: ".concat(AbstractC5868ln2.p0(60, str2)), c2296Wb3);
        String strA3 = c2296Wb3.a();
        StringBuilder sb3 = new StringBuilder("Quote poster ready — ");
        AbstractC0707Gu0.p(sb3, c2296Wb3.b, ", ", strA3, strE);
        return AbstractC0094Ax.r("success", "message", NK.h(sb3, ". Path: ", str3), true);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0101  */
    /* JADX WARN: Code duplicated, block: B:39:0x0115  */
    /* JADX WARN: Code duplicated, block: B:41:0x0119  */
    /* JADX WARN: Code duplicated, block: B:43:0x0138 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object s(byte[] bArr, String str, String str2, String str3, String str4, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1346My0 c1346My0;
        String str5;
        String str6;
        String str7;
        C5646kz0 c5646kz0;
        String str8;
        String str9;
        String str10;
        C6982py0 c6982py0;
        String str11;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C1346My0) {
            c1346My0 = (C1346My0) interfaceC4174fU;
            int i = c1346My0.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1346My0.Z = i - Integer.MIN_VALUE;
            } else {
                c1346My0 = new C1346My0(this, interfaceC4174fU);
            }
        } else {
            c1346My0 = new C1346My0(this, interfaceC4174fU);
        }
        C1346My0 c1346My1 = c1346My0;
        Object objH = c1346My1.X;
        XU xu = XU.O;
        int i2 = c1346My1.Z;
        if (i2 != 0) {
            if (i2 == 1) {
                String str12 = c1346My1.V;
                String str13 = c1346My1.U;
                str8 = c1346My1.T;
                String str14 = c1346My1.S;
                C5646kz0 c5646kz1 = c1346My1.R;
                Gg3.i(objH);
                str7 = str12;
                c5646kz0 = c5646kz1;
                str6 = str13;
                str5 = str14;
            } else if (i2 == 2) {
                C6982py0 c6982py1 = c1346My1.W;
                str9 = c1346My1.V;
                String str15 = c1346My1.U;
                String str16 = c1346My1.T;
                String str17 = c1346My1.S;
                C5646kz0 c5646kz2 = c1346My1.R;
                Gg3.i(objH);
                c6982py0 = c6982py1;
                c5646kz0 = c5646kz2;
                str10 = str15;
                str8 = str16;
                str5 = str17;
                str11 = (String) objH;
                if (str11 == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Edit ban gaya tha (", str5, ") par gallery me save nahi hua — isliye abhi koi edited photo NAHI hai."), false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR.put("_reason", "error");
                    }
                    return jSONObjectR;
                }
                C2296Wb2 c2296Wb2 = c6982py0.b;
                c1346My1.R = null;
                c1346My1.S = null;
                c1346My1.T = null;
                c1346My1.U = null;
                c1346My1.V = null;
                c1346My1.W = null;
                c1346My1.Z = 3;
                objH = c5646kz0.f(str11, c2296Wb2, str5, str8, str10, str9, "", c1346My1);
                if (objH == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
            return objH;
        }
        Gg3.i(objH);
        AX ax = AbstractC5651l00.a;
        C1450Ny0 c1450Ny0 = new C1450Ny0(this, bArr, null);
        c1346My1.R = this;
        str5 = str;
        c1346My1.S = str5;
        c1346My1.T = str2;
        str6 = str3;
        c1346My1.U = str6;
        str7 = str4;
        c1346My1.V = str7;
        c1346My1.Z = 1;
        objH = AbstractC5030if3.h(ax, c1450Ny0, c1346My1);
        if (objH == xu) {
            return xu;
        }
        c5646kz0 = this;
        str8 = str2;
        C6982py0 c6982py2 = (C6982py0) objH;
        if (c6982py2 == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str5, " ne jo bheja wo photo ki tarah khula nahi — edit NAHI hua. Dobara try karun?"), false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR2.put("_reason", "error");
            }
            return jSONObjectR2;
        }
        String strP0 = AbstractC5868ln2.p0(200, str6);
        C2296Wb2 c2296Wb3 = c6982py2.b;
        C7246qx0 c7246qx0 = new C7246qx0(c2296Wb3.c, c2296Wb3.d, strP0, c2296Wb3.b, "edit");
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C1554Oy0 c1554Oy0 = new C1554Oy0(c5646kz0, str6, c6982py2, c7246qx0, null);
        c1346My1.R = c5646kz0;
        c1346My1.S = str5;
        c1346My1.T = str8;
        c1346My1.U = str6;
        c1346My1.V = str7;
        c1346My1.W = c6982py2;
        c1346My1.Z = 2;
        Object objH2 = AbstractC5030if3.h(executorC8203uX, c1554Oy0, c1346My1);
        if (objH2 == xu) {
            return xu;
        }
        str9 = str7;
        str10 = str6;
        objH = objH2;
        c6982py0 = c6982py2;
        str11 = (String) objH;
        if (str11 == null) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Edit ban gaya tha (", str5, ") par gallery me save nahi hua — isliye abhi koi edited photo NAHI hai."), false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR.put("_reason", "error");
            }
            return jSONObjectR;
        }
        C2296Wb2 c2296Wb4 = c6982py0.b;
        c1346My1.R = null;
        c1346My1.S = null;
        c1346My1.T = null;
        c1346My1.U = null;
        c1346My1.V = null;
        c1346My1.W = null;
        c1346My1.Z = 3;
        objH = c5646kz0.f(str11, c2296Wb4, str5, str8, str10, str9, "", c1346My1);
        if (objH == xu) {
            return xu;
        }
        return objH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(String str, AbstractC5506kS1 abstractC5506kS1, InterfaceC4174fU interfaceC4174fU) {
        C1658Py0 c1658Py0;
        if (interfaceC4174fU instanceof C1658Py0) {
            c1658Py0 = (C1658Py0) interfaceC4174fU;
            int i = c1658Py0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1658Py0.T = i - Integer.MIN_VALUE;
            } else {
                c1658Py0 = new C1658Py0(this, interfaceC4174fU);
            }
        } else {
            c1658Py0 = new C1658Py0(this, interfaceC4174fU);
        }
        Object objH = c1658Py0.R;
        XU xu = XU.O;
        int i2 = c1658Py0.T;
        if (i2 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C1762Qy0 c1762Qy0 = new C1762Qy0(abstractC5506kS1, this, str, null);
            c1658Py0.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c1762Qy0, c1658Py0);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        return ((OU1) objH).O;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object u(String str, InterfaceC4174fU interfaceC4174fU) {
        C1866Ry0 c1866Ry0;
        if (interfaceC4174fU instanceof C1866Ry0) {
            c1866Ry0 = (C1866Ry0) interfaceC4174fU;
            int i = c1866Ry0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1866Ry0.T = i - Integer.MIN_VALUE;
            } else {
                c1866Ry0 = new C1866Ry0(this, interfaceC4174fU);
            }
        } else {
            c1866Ry0 = new C1866Ry0(this, interfaceC4174fU);
        }
        C1866Ry0 c1866Ry1 = c1866Ry0;
        Object objA = c1866Ry1.R;
        XU xu = XU.O;
        int i2 = c1866Ry1.T;
        if (i2 == 0) {
            Gg3.i(objA);
            C7950ta2 c7950ta2 = C7950ta2.a;
            c1866Ry1.T = 1;
            objA = c7950ta2.a(this.a, str, 4000L, c1866Ry1);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objA);
        }
        return ((Boolean) objA).booleanValue() ? " Photo user ki screen pe 'Meri photos' me khul gayi hai - wo use abhi dekh rahe hain; dobara kholne ki zarurat nahi." : " Photo screen pe apne aap nahi khul payi - user dekhna chahe to 'Meri photos' me hai.";
    }

    /* JADX WARN: Code duplicated, block: B:103:0x039b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x039c  */
    /* JADX WARN: Code duplicated, block: B:107:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:108:0x03a7 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:111:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:114:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:115:0x03cf A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:117:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:119:0x03dc A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:121:0x03e5 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0407 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x0408  */
    /* JADX WARN: Code duplicated, block: B:128:0x0420 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0427  */
    /* JADX WARN: Code duplicated, block: B:132:0x0456 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:133:0x0457  */
    /* JADX WARN: Code duplicated, block: B:135:0x045a  */
    /* JADX WARN: Code duplicated, block: B:136:0x045c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0472  */
    /* JADX WARN: Code duplicated, block: B:149:0x0487  */
    /* JADX WARN: Code duplicated, block: B:155:0x04bd A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:158:0x04cf A[Catch: all -> 0x0052, TRY_ENTER, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:160:0x04ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:161:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:165:0x04fe A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0502 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:169:0x0509  */
    /* JADX WARN: Code duplicated, block: B:170:0x050c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0510 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0544 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:175:0x054d  */
    /* JADX WARN: Code duplicated, block: B:178:0x056d  */
    /* JADX WARN: Code duplicated, block: B:179:0x056e A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0573  */
    /* JADX WARN: Code duplicated, block: B:185:0x058f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0590 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0595  */
    /* JADX WARN: Code duplicated, block: B:190:0x059b A[Catch: all -> 0x0052, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:192:0x05b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:193:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:196:0x05c6 A[Catch: all -> 0x05ed, TRY_LEAVE, TryCatch #6 {all -> 0x05ed, blocks: (B:194:0x05c0, B:196:0x05c6), top: B:241:0x05c0 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x05e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:199:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:203:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:206:0x05f7 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0615 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x0616  */
    /* JADX WARN: Code duplicated, block: B:213:0x0622 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:216:0x0647 A[Catch: all -> 0x0052, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:219:0x064f  */
    /* JADX WARN: Code duplicated, block: B:220:0x0650 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #9 {all -> 0x0052, blocks: (B:13:0x004b, B:211:0x061a, B:213:0x0622, B:215:0x0628, B:217:0x0649, B:220:0x0650, B:216:0x0647, B:204:0x05f3, B:206:0x05f7, B:163:0x04f9, B:165:0x04fe, B:167:0x0502, B:172:0x0510, B:174:0x0544, B:176:0x054f, B:179:0x056e, B:183:0x0579, B:186:0x0590, B:190:0x059b, B:31:0x00e2, B:137:0x045d, B:126:0x040e, B:128:0x0420, B:130:0x0429, B:105:0x03a1, B:108:0x03a7, B:112:0x03b6, B:115:0x03cf, B:119:0x03dc, B:121:0x03e5, B:158:0x04cf), top: B:247:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0659  */
    /* JADX WARN: Code duplicated, block: B:227:0x0663  */
    /* JADX WARN: Code duplicated, block: B:74:0x0287 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0288  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:82:0x02f3 A[Catch: all -> 0x04af, TryCatch #7 {all -> 0x04af, blocks: (B:80:0x02dc, B:82:0x02f3, B:84:0x02f7), top: B:243:0x02dc }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0339 A[Catch: all -> 0x0480, TRY_LEAVE, TryCatch #0 {all -> 0x0480, blocks: (B:89:0x0335, B:91:0x0339, B:93:0x0341, B:96:0x034a), top: B:229:0x0335 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v116, types: [java.util.Set, java.util.concurrent.ConcurrentHashMap$KeySetView] */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.util.Set, java.util.concurrent.ConcurrentHashMap$KeySetView] */
    /* JADX WARN: Type inference failed for: r0v84, types: [java.util.Set, java.util.concurrent.ConcurrentHashMap$KeySetView] */
    /* JADX WARN: Type inference failed for: r0v92, types: [java.util.Set, java.util.concurrent.ConcurrentHashMap$KeySetView] */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v39, types: [java.lang.Object, kz0] */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41, types: [java.lang.Object, kz0] */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r10v51 */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.lang.Object, kz0] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v26, types: [java.lang.Object, kz0] */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Set, java.util.concurrent.ConcurrentHashMap$KeySetView] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.util.Set, java.util.concurrent.ConcurrentHashMap$KeySetView] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r33v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r36v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r37v3 */
    /* JADX WARN: Type inference failed for: r37v5 */
    /* JADX WARN: Type inference failed for: r37v6 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v38, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v39, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v58, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v20, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v55, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v63 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v67 */
    /* JADX WARN: Type inference failed for: r7v68 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v53 */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v55 */
    public final Object v(String str, C2296Wb2 c2296Wb2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C1970Sy0 c1970Sy0;
        String strA;
        boolean zA;
        String str2;
        C5646kz0 c5646kz0;
        C5646kz0 c5646kz1;
        Object objH;
        ?? r8;
        boolean z;
        Object obj;
        String str3;
        C2296Wb2 c2296Wb3;
        String str4;
        AbstractC5506kS1 abstractC5506kS1;
        long jCurrentTimeMillis;
        String string;
        Object objH2;
        String str5;
        C5646kz0 c5646kz2;
        AbstractC5506kS1 abstractC5506kS2;
        Object obj2;
        long j;
        C2296Wb2 c2296Wb4;
        ?? r14;
        ?? r15;
        long j2;
        C6578oS1 c6578oS1D;
        String str6;
        AbstractC5506kS1 abstractC5506kS3;
        String str7;
        String str8;
        boolean z2;
        ?? r7;
        ?? r16;
        C6578oS1 c6578oS1;
        C6846pS1 c6846pS1;
        Object obj3;
        long j3;
        String str9;
        C5646kz0 c5646kz3;
        C2296Wb2 c2296Wb5;
        String str10;
        XU xu;
        String str11;
        AbstractC5506kS1 abstractC5506kS4;
        ?? r9;
        ?? r17;
        XU xu2;
        ?? r6;
        byte[] bArr;
        C6578oS1 c6578oS2;
        ?? r36;
        Object objH3;
        XU xu3;
        C2296Wb2 c2296Wb6;
        boolean z3;
        String str12;
        C6578oS1 c6578oS3;
        Object obj4;
        ?? r18;
        XU xu4;
        ?? r10;
        String str13;
        ExecutorC8203uX executorC8203uX;
        C2178Uy0 c2178Uy0;
        String str14;
        ?? r11;
        boolean z4;
        String str15;
        JSONObject jSONObject;
        ?? r19;
        XU xu5;
        ?? r12;
        C7854tC2 c7854tC2;
        String str16;
        ?? Concat;
        String strI;
        boolean z5;
        Object objU;
        int i;
        ?? r110;
        XU xu6;
        ?? r13;
        Object obj5;
        boolean z6;
        Object objJ;
        ?? r111;
        C6578oS1 c6578oS4;
        String str17;
        ?? r1;
        JSONObject jSONObject2;
        boolean z7;
        int i2;
        String strG;
        JSONObject jSONObject3;
        XU xu7;
        Object obj6;
        JSONObject jSONObjectN;
        C6578oS1 c6578oS5;
        ?? r20;
        ExecutorC8203uX executorC8203uX2;
        C2282Vy0 c2282Vy0;
        ?? r21;
        String str18;
        JSONObject jSONObject4;
        XU xu8;
        ?? r112;
        ?? r4;
        ExecutorC8203uX executorC8203uX3;
        C2386Wy0 c2386Wy0;
        JSONObject jSONObject5;
        ?? r5;
        XU xu9;
        ?? r113;
        ?? r22;
        ?? r114;
        ?? r23;
        ?? r24;
        String string2;
        ?? r25;
        ?? r26;
        C2296Wb2 c2296Wb7 = c2296Wb2;
        String str19 = " ";
        ?? r27 = "";
        if (interfaceC4174fU instanceof C1970Sy0) {
            c1970Sy0 = (C1970Sy0) interfaceC4174fU;
            int i3 = c1970Sy0.e0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1970Sy0.e0 = i3 - Integer.MIN_VALUE;
            } else {
                c1970Sy0 = new C1970Sy0(this, interfaceC4174fU);
            }
        } else {
            c1970Sy0 = new C1970Sy0(this, interfaceC4174fU);
        }
        Object obj7 = c1970Sy0.c0;
        XU xu10 = XU.O;
        ?? r28 = c1970Sy0.e0;
        String str20 = "_reason";
        String str21 = "success";
        try {
            try {
                switch (r28) {
                    case 0:
                        Gg3.i(obj7);
                        strA = AbstractC6310nS1.a(c2296Wb2);
                        C0432Ed1 c0432Ed1 = C8648wA0.a;
                        zA = C8648wA0.a();
                        String strF = zA ? AbstractC9121xx0.f() : "";
                        if (zA) {
                            AbstractC9121xx0.a.add(strF);
                            C7513rx0 c7513rx0 = new C7513rx0(strF, AbstractC6310nS1.b(str), strA, c2296Wb7.b, c2296Wb7.c, c2296Wb7.d, System.currentTimeMillis());
                            ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
                            C2074Ty0 c2074Ty0 = new C2074Ty0(this, c7513rx0, null);
                            c1970Sy0.R = this;
                            str2 = str;
                            c1970Sy0.S = str2;
                            c1970Sy0.T = c2296Wb7;
                            c1970Sy0.U = strA;
                            c1970Sy0.V = strF;
                            c1970Sy0.Z = zA;
                            c1970Sy0.e0 = 1;
                            if (AbstractC5030if3.h(executorC8203uX4, c2074Ty0, c1970Sy0) == xu10) {
                                return xu10;
                            }
                            c5646kz1 = this;
                            str3 = strF;
                            c5646kz0 = c5646kz1;
                            r28 = str3;
                        } else {
                            str2 = str;
                            c5646kz0 = this;
                            r28 = strF;
                        }
                        try {
                            ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
                            C2594Yy0 c2594Yy0 = new C2594Yy0(str2, strA, r28, null);
                            c1970Sy0.R = c5646kz0;
                            c1970Sy0.S = str2;
                            c1970Sy0.T = c2296Wb7;
                            c1970Sy0.U = r28;
                            c1970Sy0.V = null;
                            c1970Sy0.Z = zA;
                            c1970Sy0.e0 = 2;
                            objH = AbstractC5030if3.h(executorC8203uX5, c2594Yy0, c1970Sy0);
                            if (objH == xu10) {
                                return xu10;
                            }
                            r8 = r28;
                            z = zA;
                            obj = objH;
                            c2296Wb3 = c2296Wb7;
                            str4 = str2;
                            abstractC5506kS1 = (AbstractC5506kS1) obj;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            ZoneId zoneId = C7114qS1.a;
                            string = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(C7114qS1.a).toLocalDate().toString();
                            ExecutorC8203uX executorC8203uX6 = AbstractC5651l00.b;
                            C2970az0 c2970az0 = new C2970az0(c5646kz0, null);
                            c1970Sy0.R = c5646kz0;
                            c1970Sy0.S = str4;
                            c1970Sy0.T = c2296Wb3;
                            c1970Sy0.U = r8;
                            c1970Sy0.V = abstractC5506kS1;
                            c1970Sy0.W = string;
                            c1970Sy0.Z = z;
                            c1970Sy0.a0 = jCurrentTimeMillis;
                            c1970Sy0.e0 = 3;
                            objH2 = AbstractC5030if3.h(executorC8203uX6, c2970az0, c1970Sy0);
                            if (objH2 == xu10) {
                                return xu10;
                            }
                            str5 = str4;
                            c5646kz2 = c5646kz0;
                            abstractC5506kS2 = abstractC5506kS1;
                            obj2 = objH2;
                            j = jCurrentTimeMillis;
                            c2296Wb4 = c2296Wb3;
                            r14 = r8;
                            j2 = j;
                            try {
                                C6846pS1 c6846pS2 = (C6846pS1) obj2;
                                c6578oS1D = C7114qS1.d(abstractC5506kS2, c6846pS2, j2, false, 24);
                                str6 = "message";
                                if (c6578oS1D.a == 1 || !(abstractC5506kS2 instanceof C4168fS1)) {
                                    abstractC5506kS3 = abstractC5506kS2;
                                    str7 = str5;
                                    str8 = string;
                                    z2 = z;
                                    r7 = r14;
                                    r16 = c5646kz2;
                                    c6578oS1 = c6578oS1D;
                                    xu = xu10;
                                    if (z2) {
                                        c1970Sy0.R = r16;
                                        c1970Sy0.S = str7;
                                        c1970Sy0.T = c2296Wb4;
                                        c1970Sy0.U = r7;
                                        c1970Sy0.V = abstractC5506kS3;
                                        c1970Sy0.W = str8;
                                        c1970Sy0.X = c6578oS1;
                                        c1970Sy0.Y = null;
                                        c1970Sy0.Z = z2;
                                        c1970Sy0.e0 = 8;
                                        if (r16.t(r7, abstractC5506kS3, c1970Sy0) == xu) {
                                            return xu;
                                        }
                                        ?? r37 = r7;
                                        str11 = str8;
                                        abstractC5506kS4 = abstractC5506kS3;
                                        r9 = r37;
                                        z2 = z2;
                                        xu = xu;
                                        r16 = r16;
                                        ?? r38 = r9;
                                        abstractC5506kS3 = abstractC5506kS4;
                                        str8 = str11;
                                        r7 = r38;
                                    }
                                    if (c6578oS1.a == 3) {
                                        if (abstractC5506kS3 instanceof C4436gS1) {
                                            if (((C4436gS1) abstractC5506kS3).b > 0) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            if (z7) {
                                                C8770wd3.a0 = new C7082qK1(str7, c2296Wb4.a(), System.currentTimeMillis(), C4133fJ2.b.get(), ((C4436gS1) abstractC5506kS3).b, ((C4436gS1) abstractC5506kS3).c);
                                                ZoneId zoneId2 = C7114qS1.a;
                                                int i4 = ((C4436gS1) abstractC5506kS3).b;
                                                i2 = ((C4436gS1) abstractC5506kS3).c;
                                                if (i2 > 0) {
                                                    strG = AbstractC1329Mu.g("is hafte ki ", i2, " premium photos me se");
                                                } else {
                                                    strG = "premium photos me se";
                                                }
                                                String strI2 = AbstractC0094Ax.i("Ye photo normal tareeke se NAHI bani (wahan mana ho gayi). Premium tareeke se ban sakti hai. User se POOCHO: 'Ye premium tareeke se bana doon? Tumhari ", strG, " 1 kategi (", i4, " bachi hain).' Wo haan bole tabhi generate_image ko premium=true ke saath bulao (wahi photo). Na bole to mat banao. Khud se dobara mat bhejo. Photo abhi NAHI bani.");
                                                jSONObject3 = new JSONObject();
                                                jSONObject3.put(str21, false);
                                                jSONObject3.put(str6, strI2);
                                                if (!AbstractC8011tn2.o("needs_input")) {
                                                    jSONObject3.put(str20, "needs_input");
                                                }
                                                if (z2) {
                                                    AbstractC9121xx0.a.remove(r7);
                                                }
                                                return jSONObject3;
                                            }
                                        }
                                        String str22 = c6578oS1.b;
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put(str21, false);
                                        jSONObject2.put(str6, str22);
                                        if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                            jSONObject2.put(str20, "blocked_by_policy");
                                        }
                                        if (z2) {
                                            AbstractC9121xx0.a.remove(r7);
                                        }
                                        return jSONObject2;
                                    }
                                    c1970Sy0.R = r16;
                                    c1970Sy0.S = r7;
                                    c1970Sy0.T = str8;
                                    c1970Sy0.U = c6578oS1;
                                    c1970Sy0.V = null;
                                    c1970Sy0.W = null;
                                    c1970Sy0.X = null;
                                    c1970Sy0.Y = null;
                                    c1970Sy0.Z = z2;
                                    c1970Sy0.e0 = 9;
                                    objJ = r16.j(str7, c1970Sy0);
                                    if (objJ == xu) {
                                        return xu;
                                    }
                                    r111 = r16;
                                    ?? r39 = r7;
                                    c6578oS4 = c6578oS1;
                                    str17 = str8;
                                    r1 = r39;
                                    obj6 = objJ;
                                    r27 = z2;
                                    xu7 = xu;
                                    try {
                                        jSONObjectN = (JSONObject) obj6;
                                        if (c6578oS4.d) {
                                            executorC8203uX2 = AbstractC5651l00.b;
                                            c2282Vy0 = new C2282Vy0(r111, str17, null);
                                            c1970Sy0.R = r111;
                                            c1970Sy0.S = r1;
                                            c1970Sy0.T = str17;
                                            c1970Sy0.U = c6578oS4;
                                            c1970Sy0.V = jSONObjectN;
                                            c1970Sy0.Z = r27;
                                            c1970Sy0.e0 = 10;
                                            if (AbstractC5030if3.h(executorC8203uX2, c2282Vy0, c1970Sy0) == xu7) {
                                                return xu7;
                                            }
                                            r21 = r1;
                                            str18 = str17;
                                            jSONObject4 = jSONObjectN;
                                            r22 = r27;
                                            r113 = r111;
                                            xu9 = xu7;
                                            jSONObjectN = jSONObject4;
                                            str17 = str18;
                                            c6578oS5 = c6578oS4;
                                            r20 = r21;
                                            r4 = r22;
                                            r112 = r113;
                                            xu8 = xu9;
                                        } else {
                                            c6578oS5 = c6578oS4;
                                            r20 = r1;
                                            r4 = r27;
                                            r112 = r111;
                                            xu8 = xu7;
                                        }
                                        r24 = r4;
                                        r23 = r20;
                                        r114 = r112;
                                        if (c6578oS5.e) {
                                            executorC8203uX3 = AbstractC5651l00.b;
                                            c2386Wy0 = new C2386Wy0(r112, str17, null);
                                            c1970Sy0.R = r112;
                                            c1970Sy0.S = r20;
                                            c1970Sy0.T = c6578oS5;
                                            c1970Sy0.U = jSONObjectN;
                                            c1970Sy0.V = null;
                                            c1970Sy0.Z = r4;
                                            c1970Sy0.e0 = 11;
                                            if (AbstractC5030if3.h(executorC8203uX3, c2386Wy0, c1970Sy0) == xu8) {
                                                return xu8;
                                            }
                                            jSONObject5 = jSONObjectN;
                                            r5 = r112;
                                            r26 = r4;
                                            r25 = r20;
                                            jSONObjectN = jSONObject5;
                                            r114 = r5;
                                            r24 = r26;
                                            r23 = r25;
                                        }
                                        if (c6578oS5.f.length() > 0 || !jSONObjectN.optBoolean(str21)) {
                                            string2 = c6578oS5.b;
                                        } else {
                                            string2 = AbstractC5868ln2.s0(c6578oS5.b + str19 + c6578oS5.f).toString();
                                        }
                                        if (string2.length() == 0) {
                                            r114.getClass();
                                            jSONObjectN = n(string2, jSONObjectN);
                                        }
                                        if (r24 != 0) {
                                            AbstractC9121xx0.a.remove(r23);
                                        }
                                        return jSONObjectN;
                                    } catch (Throwable th) {
                                        th = th;
                                        r28 = r1;
                                    }
                                } else {
                                    AX ax = AbstractC5651l00.a;
                                    C2490Xy0 c2490Xy0 = new C2490Xy0((C4168fS1) abstractC5506kS2, c2296Wb4, null);
                                    c1970Sy0.R = c5646kz2;
                                    c1970Sy0.S = str5;
                                    c1970Sy0.T = c2296Wb4;
                                    c1970Sy0.U = r14;
                                    c1970Sy0.V = abstractC5506kS2;
                                    c1970Sy0.W = string;
                                    c1970Sy0.X = c6846pS2;
                                    c1970Sy0.Y = c6578oS1D;
                                    c1970Sy0.Z = z;
                                    c1970Sy0.a0 = j2;
                                    c1970Sy0.e0 = 4;
                                    Object objH4 = AbstractC5030if3.h(ax, c2490Xy0, c1970Sy0);
                                    XU xu11 = xu10;
                                    if (objH4 == xu11) {
                                        return xu11;
                                    }
                                    c6846pS1 = c6846pS2;
                                    obj3 = objH4;
                                    j3 = j2;
                                    abstractC5506kS3 = abstractC5506kS2;
                                    str9 = string;
                                    r27 = z;
                                    r28 = r14;
                                    String str23 = str5;
                                    c5646kz3 = c5646kz2;
                                    c2296Wb5 = c2296Wb4;
                                    str10 = str23;
                                    r6 = objH4;
                                    xu2 = xu11;
                                    r17 = r27;
                                    try {
                                        bArr = (byte[]) obj3;
                                        try {
                                            if (bArr == null) {
                                                ?? r29 = r27;
                                                String str24 = str19;
                                                String str25 = str20;
                                                str6 = str6;
                                                str21 = str21;
                                                C6578oS1 c6578oS1D2 = C7114qS1.d(new C2830aS1("not a picture"), c6846pS1, j3, false, 24);
                                                z2 = r29 == true ? 1 : 0;
                                                str20 = str25;
                                                String str26 = str10;
                                                c2296Wb4 = c2296Wb5;
                                                c6578oS1 = c6578oS1D2;
                                                r16 = c5646kz3;
                                                str8 = str9;
                                                str19 = str24;
                                                str7 = str26;
                                                r7 = r28;
                                                xu = xu2;
                                                if (z2) {
                                                    c1970Sy0.R = r16;
                                                    c1970Sy0.S = str7;
                                                    c1970Sy0.T = c2296Wb4;
                                                    c1970Sy0.U = r7;
                                                    c1970Sy0.V = abstractC5506kS3;
                                                    c1970Sy0.W = str8;
                                                    c1970Sy0.X = c6578oS1;
                                                    c1970Sy0.Y = null;
                                                    c1970Sy0.Z = z2;
                                                    c1970Sy0.e0 = 8;
                                                    if (r16.t(r7, abstractC5506kS3, c1970Sy0) == xu) {
                                                        return xu;
                                                    }
                                                    ?? r310 = r7;
                                                    str11 = str8;
                                                    abstractC5506kS4 = abstractC5506kS3;
                                                    r9 = r310;
                                                    z2 = z2;
                                                    xu = xu;
                                                    r16 = r16;
                                                    ?? r311 = r9;
                                                    abstractC5506kS3 = abstractC5506kS4;
                                                    str8 = str11;
                                                    r7 = r311;
                                                }
                                                if (c6578oS1.a == 3) {
                                                    if (abstractC5506kS3 instanceof C4436gS1) {
                                                        if (((C4436gS1) abstractC5506kS3).b > 0) {
                                                            z7 = true;
                                                        } else {
                                                            z7 = false;
                                                        }
                                                        if (z7) {
                                                            C8770wd3.a0 = new C7082qK1(str7, c2296Wb4.a(), System.currentTimeMillis(), C4133fJ2.b.get(), ((C4436gS1) abstractC5506kS3).b, ((C4436gS1) abstractC5506kS3).c);
                                                            ZoneId zoneId3 = C7114qS1.a;
                                                            int i5 = ((C4436gS1) abstractC5506kS3).b;
                                                            i2 = ((C4436gS1) abstractC5506kS3).c;
                                                            if (i2 > 0) {
                                                                strG = AbstractC1329Mu.g("is hafte ki ", i2, " premium photos me se");
                                                            } else {
                                                                strG = "premium photos me se";
                                                            }
                                                            String strI3 = AbstractC0094Ax.i("Ye photo normal tareeke se NAHI bani (wahan mana ho gayi). Premium tareeke se ban sakti hai. User se POOCHO: 'Ye premium tareeke se bana doon? Tumhari ", strG, " 1 kategi (", i5, " bachi hain).' Wo haan bole tabhi generate_image ko premium=true ke saath bulao (wahi photo). Na bole to mat banao. Khud se dobara mat bhejo. Photo abhi NAHI bani.");
                                                            jSONObject3 = new JSONObject();
                                                            jSONObject3.put(str21, false);
                                                            jSONObject3.put(str6, strI3);
                                                            if (!AbstractC8011tn2.o("needs_input")) {
                                                                jSONObject3.put(str20, "needs_input");
                                                            }
                                                            if (z2) {
                                                                AbstractC9121xx0.a.remove(r7);
                                                            }
                                                            return jSONObject3;
                                                        }
                                                    }
                                                    String str27 = c6578oS1.b;
                                                    jSONObject2 = new JSONObject();
                                                    jSONObject2.put(str21, false);
                                                    jSONObject2.put(str6, str27);
                                                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                                        jSONObject2.put(str20, "blocked_by_policy");
                                                    }
                                                    if (z2) {
                                                        AbstractC9121xx0.a.remove(r7);
                                                    }
                                                    return jSONObject2;
                                                }
                                                c1970Sy0.R = r16;
                                                c1970Sy0.S = r7;
                                                c1970Sy0.T = str8;
                                                c1970Sy0.U = c6578oS1;
                                                c1970Sy0.V = null;
                                                c1970Sy0.W = null;
                                                c1970Sy0.X = null;
                                                c1970Sy0.Y = null;
                                                c1970Sy0.Z = z2;
                                                c1970Sy0.e0 = 9;
                                                objJ = r16.j(str7, c1970Sy0);
                                                if (objJ == xu) {
                                                    return xu;
                                                }
                                                r111 = r16;
                                                ?? r312 = r7;
                                                c6578oS4 = c6578oS1;
                                                str17 = str8;
                                                r1 = r312;
                                                obj6 = objJ;
                                                r27 = z2;
                                                xu7 = xu;
                                                jSONObjectN = (JSONObject) obj6;
                                                if (c6578oS4.d) {
                                                    executorC8203uX2 = AbstractC5651l00.b;
                                                    c2282Vy0 = new C2282Vy0(r111, str17, null);
                                                    c1970Sy0.R = r111;
                                                    c1970Sy0.S = r1;
                                                    c1970Sy0.T = str17;
                                                    c1970Sy0.U = c6578oS4;
                                                    c1970Sy0.V = jSONObjectN;
                                                    c1970Sy0.Z = r27;
                                                    c1970Sy0.e0 = 10;
                                                    if (AbstractC5030if3.h(executorC8203uX2, c2282Vy0, c1970Sy0) == xu7) {
                                                        return xu7;
                                                    }
                                                    r21 = r1;
                                                    str18 = str17;
                                                    jSONObject4 = jSONObjectN;
                                                    r22 = r27;
                                                    r113 = r111;
                                                    xu9 = xu7;
                                                    jSONObjectN = jSONObject4;
                                                    str17 = str18;
                                                    c6578oS5 = c6578oS4;
                                                    r20 = r21;
                                                    r4 = r22;
                                                    r112 = r113;
                                                    xu8 = xu9;
                                                } else {
                                                    c6578oS5 = c6578oS4;
                                                    r20 = r1;
                                                    r4 = r27;
                                                    r112 = r111;
                                                    xu8 = xu7;
                                                }
                                                r24 = r4;
                                                r23 = r20;
                                                r114 = r112;
                                                if (c6578oS5.e) {
                                                    executorC8203uX3 = AbstractC5651l00.b;
                                                    c2386Wy0 = new C2386Wy0(r112, str17, null);
                                                    c1970Sy0.R = r112;
                                                    c1970Sy0.S = r20;
                                                    c1970Sy0.T = c6578oS5;
                                                    c1970Sy0.U = jSONObjectN;
                                                    c1970Sy0.V = null;
                                                    c1970Sy0.Z = r4;
                                                    c1970Sy0.e0 = 11;
                                                    if (AbstractC5030if3.h(executorC8203uX3, c2386Wy0, c1970Sy0) == xu8) {
                                                        return xu8;
                                                    }
                                                    jSONObject5 = jSONObjectN;
                                                    r5 = r112;
                                                    r26 = r4;
                                                    r25 = r20;
                                                    jSONObjectN = jSONObject5;
                                                    r114 = r5;
                                                    r24 = r26;
                                                    r23 = r25;
                                                }
                                                if (c6578oS5.f.length() > 0) {
                                                    string2 = c6578oS5.b;
                                                } else {
                                                    string2 = c6578oS5.b;
                                                }
                                                if (string2.length() == 0) {
                                                    r114.getClass();
                                                    jSONObjectN = n(string2, jSONObjectN);
                                                }
                                                if (r24 != 0) {
                                                    AbstractC9121xx0.a.remove(r23);
                                                }
                                                return jSONObjectN;
                                            }
                                            try {
                                                XU xu12 = xu2;
                                                c6578oS2 = c6578oS1D;
                                                r36 = r27;
                                                try {
                                                    C7246qx0 c7246qx0 = new C7246qx0(str10, c2296Wb5.b, c2296Wb5.c, c2296Wb5.d, "relay", ((C4168fS1) abstractC5506kS3).d, r28, ((C4168fS1) abstractC5506kS3).e);
                                                    ExecutorC8203uX executorC8203uX7 = AbstractC5651l00.b;
                                                    C2698Zy0 c2698Zy0 = new C2698Zy0(c5646kz3, str10, bArr, c7246qx0, null);
                                                    c1970Sy0.R = c5646kz3;
                                                    c1970Sy0.S = str10;
                                                    c1970Sy0.T = c2296Wb5;
                                                    c1970Sy0.U = r28;
                                                    c1970Sy0.V = abstractC5506kS3;
                                                    c1970Sy0.W = str9;
                                                    c1970Sy0.X = c6578oS2;
                                                    c1970Sy0.Y = null;
                                                    c1970Sy0.Z = r36;
                                                    c1970Sy0.e0 = 5;
                                                    objH3 = AbstractC5030if3.h(executorC8203uX7, c2698Zy0, c1970Sy0);
                                                    xu3 = xu12;
                                                    if (objH3 == xu3) {
                                                        return xu3;
                                                    }
                                                    c2296Wb6 = c2296Wb5;
                                                    z3 = r36 == true ? 1 : 0;
                                                    str12 = str9;
                                                    c6578oS3 = c6578oS2;
                                                    obj4 = objH3;
                                                    r10 = r28;
                                                    xu4 = xu3;
                                                    r18 = r17;
                                                    str13 = (String) obj4;
                                                    if (str13 == null) {
                                                        if (z3 || ((C4168fS1) abstractC5506kS3).d.length() <= 0) {
                                                            str15 = "Image ban gayi thi par gallery me save nahi hui.";
                                                        } else {
                                                            str15 = "Image ban gayi thi par abhi gallery me save nahi hui. Wo 7 din tak menu ke 'Meri photos' me rahegi - wahan se download ho jayegi, aur agli baar main khud bhi save karne ki koshish karungi.";
                                                        }
                                                        jSONObject = new JSONObject();
                                                        jSONObject.put(str21, false);
                                                        jSONObject.put(str6, str15);
                                                        if (!AbstractC8011tn2.o("error")) {
                                                            jSONObject.put(str20, "error");
                                                        }
                                                        if (z3) {
                                                            AbstractC9121xx0.a.remove(r10);
                                                        }
                                                        return jSONObject;
                                                    }
                                                    C6446ny0.a.b(str13, str10, c2296Wb6);
                                                    r12 = r10;
                                                    xu5 = xu4;
                                                    r19 = r18;
                                                    if (c6578oS3.c) {
                                                        executorC8203uX = AbstractC5651l00.b;
                                                        c2178Uy0 = new C2178Uy0(c5646kz3, str12, null);
                                                        c1970Sy0.R = c5646kz3;
                                                        c1970Sy0.S = c2296Wb6;
                                                        c1970Sy0.T = r10;
                                                        c1970Sy0.U = c6578oS3;
                                                        c1970Sy0.V = str13;
                                                        c1970Sy0.W = null;
                                                        c1970Sy0.X = null;
                                                        c1970Sy0.Z = z3;
                                                        c1970Sy0.e0 = 6;
                                                        if (AbstractC5030if3.h(executorC8203uX, c2178Uy0, c1970Sy0) == xu4) {
                                                            return xu4;
                                                        }
                                                        str14 = str13;
                                                        r11 = r10;
                                                        z4 = z3 ? 1 : 0;
                                                        xu6 = xu4;
                                                        r110 = r18;
                                                        str13 = str14;
                                                        z3 = z4;
                                                        r12 = r11;
                                                        xu5 = xu6;
                                                        r19 = r110;
                                                    }
                                                    c7854tC2 = C7854tC2.a;
                                                    ZoneId zoneId4 = C7114qS1.a;
                                                    String str28 = c2296Wb6.b;
                                                    String strA2 = c2296Wb6.a();
                                                    str16 = c6578oS3.b;
                                                    if (str16.length() > 0) {
                                                        Concat = str19.concat(str16);
                                                    } else {
                                                        Concat = r19;
                                                    }
                                                    strI = AbstractC1329Mu.i(Concat, " Path: ", str13, AbstractC0094Ax.n("Image ban gayi aur gallery me save ho gayi - ", str28, ", ", strA2, "."));
                                                    c1970Sy0.R = r12;
                                                    c1970Sy0.S = c7854tC2;
                                                    c1970Sy0.T = strI;
                                                    c1970Sy0.U = null;
                                                    c1970Sy0.V = null;
                                                    c1970Sy0.W = null;
                                                    c1970Sy0.X = null;
                                                    c1970Sy0.Z = z3;
                                                    z5 = true;
                                                    c1970Sy0.b0 = 1;
                                                    c1970Sy0.e0 = 7;
                                                    objU = c5646kz3.u(str13, c1970Sy0);
                                                    if (objU == xu5) {
                                                        return xu5;
                                                    }
                                                    i = 1;
                                                    obj5 = objU;
                                                    r13 = r12;
                                                    if (i != 0) {
                                                        z6 = z5;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    JSONObject jSONObjectC = C7854tC2.c(c7854tC2, z6, strI + obj5);
                                                    if (z3) {
                                                        AbstractC9121xx0.a.remove(r13);
                                                    }
                                                    return jSONObjectC;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    r6 = r36 == true ? 1 : 0;
                                                    r27 = r6;
                                                    if (r27 != 0) {
                                                        AbstractC9121xx0.a.remove(r28);
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r6 = r27;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                r27 = z;
                                r15 = r14;
                                r28 = r15;
                            }
                            if (r27 != 0) {
                                AbstractC9121xx0.a.remove(r28);
                            }
                            throw th;
                        } catch (Throwable th7) {
                            th = th7;
                            r27 = zA;
                        }
                        break;
                    case 1:
                        boolean z8 = c1970Sy0.Z;
                        String str29 = (String) c1970Sy0.V;
                        strA = (String) c1970Sy0.U;
                        C2296Wb2 c2296Wb8 = (C2296Wb2) c1970Sy0.T;
                        String str30 = (String) c1970Sy0.S;
                        c5646kz1 = (C5646kz0) c1970Sy0.R;
                        Gg3.i(obj7);
                        zA = z8;
                        c2296Wb7 = c2296Wb8;
                        str2 = str30;
                        str3 = str29;
                        c5646kz0 = c5646kz1;
                        r28 = str3;
                        ExecutorC8203uX executorC8203uX8 = AbstractC5651l00.b;
                        C2594Yy0 c2594Yy1 = new C2594Yy0(str2, strA, r28, null);
                        c1970Sy0.R = c5646kz0;
                        c1970Sy0.S = str2;
                        c1970Sy0.T = c2296Wb7;
                        c1970Sy0.U = r28;
                        c1970Sy0.V = null;
                        c1970Sy0.Z = zA;
                        c1970Sy0.e0 = 2;
                        objH = AbstractC5030if3.h(executorC8203uX8, c2594Yy1, c1970Sy0);
                        if (objH == xu10) {
                            return xu10;
                        }
                        r8 = r28;
                        z = zA;
                        obj = objH;
                        c2296Wb3 = c2296Wb7;
                        str4 = str2;
                        abstractC5506kS1 = (AbstractC5506kS1) obj;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        ZoneId zoneId5 = C7114qS1.a;
                        string = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(C7114qS1.a).toLocalDate().toString();
                        ExecutorC8203uX executorC8203uX9 = AbstractC5651l00.b;
                        C2970az0 c2970az1 = new C2970az0(c5646kz0, null);
                        c1970Sy0.R = c5646kz0;
                        c1970Sy0.S = str4;
                        c1970Sy0.T = c2296Wb3;
                        c1970Sy0.U = r8;
                        c1970Sy0.V = abstractC5506kS1;
                        c1970Sy0.W = string;
                        c1970Sy0.Z = z;
                        c1970Sy0.a0 = jCurrentTimeMillis;
                        c1970Sy0.e0 = 3;
                        objH2 = AbstractC5030if3.h(executorC8203uX9, c2970az1, c1970Sy0);
                        if (objH2 == xu10) {
                            return xu10;
                        }
                        str5 = str4;
                        c5646kz2 = c5646kz0;
                        abstractC5506kS2 = abstractC5506kS1;
                        obj2 = objH2;
                        j = jCurrentTimeMillis;
                        c2296Wb4 = c2296Wb3;
                        r14 = r8;
                        j2 = j;
                        C6846pS1 c6846pS3 = (C6846pS1) obj2;
                        c6578oS1D = C7114qS1.d(abstractC5506kS2, c6846pS3, j2, false, 24);
                        str6 = "message";
                        if (c6578oS1D.a == 1) {
                        }
                        abstractC5506kS3 = abstractC5506kS2;
                        str7 = str5;
                        str8 = string;
                        z2 = z;
                        r7 = r14;
                        r16 = c5646kz2;
                        c6578oS1 = c6578oS1D;
                        xu = xu10;
                        if (z2) {
                            c1970Sy0.R = r16;
                            c1970Sy0.S = str7;
                            c1970Sy0.T = c2296Wb4;
                            c1970Sy0.U = r7;
                            c1970Sy0.V = abstractC5506kS3;
                            c1970Sy0.W = str8;
                            c1970Sy0.X = c6578oS1;
                            c1970Sy0.Y = null;
                            c1970Sy0.Z = z2;
                            c1970Sy0.e0 = 8;
                            if (r16.t(r7, abstractC5506kS3, c1970Sy0) == xu) {
                                return xu;
                            }
                            ?? r313 = r7;
                            str11 = str8;
                            abstractC5506kS4 = abstractC5506kS3;
                            r9 = r313;
                            z2 = z2;
                            xu = xu;
                            r16 = r16;
                            ?? r314 = r9;
                            abstractC5506kS3 = abstractC5506kS4;
                            str8 = str11;
                            r7 = r314;
                        }
                        if (c6578oS1.a == 3) {
                            if (abstractC5506kS3 instanceof C4436gS1) {
                                if (((C4436gS1) abstractC5506kS3).b > 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (z7) {
                                    C8770wd3.a0 = new C7082qK1(str7, c2296Wb4.a(), System.currentTimeMillis(), C4133fJ2.b.get(), ((C4436gS1) abstractC5506kS3).b, ((C4436gS1) abstractC5506kS3).c);
                                    ZoneId zoneId6 = C7114qS1.a;
                                    int i6 = ((C4436gS1) abstractC5506kS3).b;
                                    i2 = ((C4436gS1) abstractC5506kS3).c;
                                    if (i2 > 0) {
                                        strG = AbstractC1329Mu.g("is hafte ki ", i2, " premium photos me se");
                                    } else {
                                        strG = "premium photos me se";
                                    }
                                    String strI4 = AbstractC0094Ax.i("Ye photo normal tareeke se NAHI bani (wahan mana ho gayi). Premium tareeke se ban sakti hai. User se POOCHO: 'Ye premium tareeke se bana doon? Tumhari ", strG, " 1 kategi (", i6, " bachi hain).' Wo haan bole tabhi generate_image ko premium=true ke saath bulao (wahi photo). Na bole to mat banao. Khud se dobara mat bhejo. Photo abhi NAHI bani.");
                                    jSONObject3 = new JSONObject();
                                    jSONObject3.put(str21, false);
                                    jSONObject3.put(str6, strI4);
                                    if (!AbstractC8011tn2.o("needs_input")) {
                                        jSONObject3.put(str20, "needs_input");
                                    }
                                    if (z2) {
                                        AbstractC9121xx0.a.remove(r7);
                                    }
                                    return jSONObject3;
                                }
                            }
                            String str210 = c6578oS1.b;
                            jSONObject2 = new JSONObject();
                            jSONObject2.put(str21, false);
                            jSONObject2.put(str6, str210);
                            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                jSONObject2.put(str20, "blocked_by_policy");
                            }
                            if (z2) {
                                AbstractC9121xx0.a.remove(r7);
                            }
                            return jSONObject2;
                        }
                        c1970Sy0.R = r16;
                        c1970Sy0.S = r7;
                        c1970Sy0.T = str8;
                        c1970Sy0.U = c6578oS1;
                        c1970Sy0.V = null;
                        c1970Sy0.W = null;
                        c1970Sy0.X = null;
                        c1970Sy0.Y = null;
                        c1970Sy0.Z = z2;
                        c1970Sy0.e0 = 9;
                        objJ = r16.j(str7, c1970Sy0);
                        if (objJ == xu) {
                            return xu;
                        }
                        r111 = r16;
                        ?? r315 = r7;
                        c6578oS4 = c6578oS1;
                        str17 = str8;
                        r1 = r315;
                        obj6 = objJ;
                        r27 = z2;
                        xu7 = xu;
                        jSONObjectN = (JSONObject) obj6;
                        if (c6578oS4.d) {
                            executorC8203uX2 = AbstractC5651l00.b;
                            c2282Vy0 = new C2282Vy0(r111, str17, null);
                            c1970Sy0.R = r111;
                            c1970Sy0.S = r1;
                            c1970Sy0.T = str17;
                            c1970Sy0.U = c6578oS4;
                            c1970Sy0.V = jSONObjectN;
                            c1970Sy0.Z = r27;
                            c1970Sy0.e0 = 10;
                            if (AbstractC5030if3.h(executorC8203uX2, c2282Vy0, c1970Sy0) == xu7) {
                                return xu7;
                            }
                            r21 = r1;
                            str18 = str17;
                            jSONObject4 = jSONObjectN;
                            r22 = r27;
                            r113 = r111;
                            xu9 = xu7;
                            jSONObjectN = jSONObject4;
                            str17 = str18;
                            c6578oS5 = c6578oS4;
                            r20 = r21;
                            r4 = r22;
                            r112 = r113;
                            xu8 = xu9;
                        } else {
                            c6578oS5 = c6578oS4;
                            r20 = r1;
                            r4 = r27;
                            r112 = r111;
                            xu8 = xu7;
                        }
                        r24 = r4;
                        r23 = r20;
                        r114 = r112;
                        if (c6578oS5.e) {
                            executorC8203uX3 = AbstractC5651l00.b;
                            c2386Wy0 = new C2386Wy0(r112, str17, null);
                            c1970Sy0.R = r112;
                            c1970Sy0.S = r20;
                            c1970Sy0.T = c6578oS5;
                            c1970Sy0.U = jSONObjectN;
                            c1970Sy0.V = null;
                            c1970Sy0.Z = r4;
                            c1970Sy0.e0 = 11;
                            if (AbstractC5030if3.h(executorC8203uX3, c2386Wy0, c1970Sy0) == xu8) {
                                return xu8;
                            }
                            jSONObject5 = jSONObjectN;
                            r5 = r112;
                            r26 = r4;
                            r25 = r20;
                            jSONObjectN = jSONObject5;
                            r114 = r5;
                            r24 = r26;
                            r23 = r25;
                        }
                        if (c6578oS5.f.length() > 0) {
                            string2 = c6578oS5.b;
                        } else {
                            string2 = c6578oS5.b;
                        }
                        if (string2.length() == 0) {
                            r114.getClass();
                            jSONObjectN = n(string2, jSONObjectN);
                        }
                        if (r24 != 0) {
                            AbstractC9121xx0.a.remove(r23);
                        }
                        return jSONObjectN;
                    case 2:
                        z = c1970Sy0.Z;
                        r8 = (String) c1970Sy0.U;
                        c2296Wb7 = (C2296Wb2) c1970Sy0.T;
                        str2 = (String) c1970Sy0.S;
                        c5646kz0 = (C5646kz0) c1970Sy0.R;
                        try {
                            Gg3.i(obj7);
                            obj = obj7;
                            r8 = r8;
                            c2296Wb3 = c2296Wb7;
                            str4 = str2;
                            abstractC5506kS1 = (AbstractC5506kS1) obj;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            ZoneId zoneId7 = C7114qS1.a;
                            string = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(C7114qS1.a).toLocalDate().toString();
                            ExecutorC8203uX executorC8203uX10 = AbstractC5651l00.b;
                            C2970az0 c2970az2 = new C2970az0(c5646kz0, null);
                            c1970Sy0.R = c5646kz0;
                            c1970Sy0.S = str4;
                            c1970Sy0.T = c2296Wb3;
                            c1970Sy0.U = r8;
                            c1970Sy0.V = abstractC5506kS1;
                            c1970Sy0.W = string;
                            c1970Sy0.Z = z;
                            c1970Sy0.a0 = jCurrentTimeMillis;
                            c1970Sy0.e0 = 3;
                            objH2 = AbstractC5030if3.h(executorC8203uX10, c2970az2, c1970Sy0);
                            if (objH2 == xu10) {
                                return xu10;
                            }
                            str5 = str4;
                            c5646kz2 = c5646kz0;
                            abstractC5506kS2 = abstractC5506kS1;
                            obj2 = objH2;
                            j = jCurrentTimeMillis;
                            c2296Wb4 = c2296Wb3;
                            r14 = r8;
                            j2 = j;
                            C6846pS1 c6846pS4 = (C6846pS1) obj2;
                            c6578oS1D = C7114qS1.d(abstractC5506kS2, c6846pS4, j2, false, 24);
                            str6 = "message";
                            if (c6578oS1D.a == 1) {
                            }
                            abstractC5506kS3 = abstractC5506kS2;
                            str7 = str5;
                            str8 = string;
                            z2 = z;
                            r7 = r14;
                            r16 = c5646kz2;
                            c6578oS1 = c6578oS1D;
                            xu = xu10;
                            if (z2) {
                                c1970Sy0.R = r16;
                                c1970Sy0.S = str7;
                                c1970Sy0.T = c2296Wb4;
                                c1970Sy0.U = r7;
                                c1970Sy0.V = abstractC5506kS3;
                                c1970Sy0.W = str8;
                                c1970Sy0.X = c6578oS1;
                                c1970Sy0.Y = null;
                                c1970Sy0.Z = z2;
                                c1970Sy0.e0 = 8;
                                if (r16.t(r7, abstractC5506kS3, c1970Sy0) == xu) {
                                    return xu;
                                }
                                ?? r316 = r7;
                                str11 = str8;
                                abstractC5506kS4 = abstractC5506kS3;
                                r9 = r316;
                                z2 = z2;
                                xu = xu;
                                r16 = r16;
                                ?? r317 = r9;
                                abstractC5506kS3 = abstractC5506kS4;
                                str8 = str11;
                                r7 = r317;
                            }
                            if (c6578oS1.a == 3) {
                                if (abstractC5506kS3 instanceof C4436gS1) {
                                    if (((C4436gS1) abstractC5506kS3).b > 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (z7) {
                                        C8770wd3.a0 = new C7082qK1(str7, c2296Wb4.a(), System.currentTimeMillis(), C4133fJ2.b.get(), ((C4436gS1) abstractC5506kS3).b, ((C4436gS1) abstractC5506kS3).c);
                                        ZoneId zoneId8 = C7114qS1.a;
                                        int i7 = ((C4436gS1) abstractC5506kS3).b;
                                        i2 = ((C4436gS1) abstractC5506kS3).c;
                                        if (i2 > 0) {
                                            strG = AbstractC1329Mu.g("is hafte ki ", i2, " premium photos me se");
                                        } else {
                                            strG = "premium photos me se";
                                        }
                                        String strI5 = AbstractC0094Ax.i("Ye photo normal tareeke se NAHI bani (wahan mana ho gayi). Premium tareeke se ban sakti hai. User se POOCHO: 'Ye premium tareeke se bana doon? Tumhari ", strG, " 1 kategi (", i7, " bachi hain).' Wo haan bole tabhi generate_image ko premium=true ke saath bulao (wahi photo). Na bole to mat banao. Khud se dobara mat bhejo. Photo abhi NAHI bani.");
                                        jSONObject3 = new JSONObject();
                                        jSONObject3.put(str21, false);
                                        jSONObject3.put(str6, strI5);
                                        if (!AbstractC8011tn2.o("needs_input")) {
                                            jSONObject3.put(str20, "needs_input");
                                        }
                                        if (z2) {
                                            AbstractC9121xx0.a.remove(r7);
                                        }
                                        return jSONObject3;
                                    }
                                }
                                String str211 = c6578oS1.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put(str21, false);
                                jSONObject2.put(str6, str211);
                                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                    jSONObject2.put(str20, "blocked_by_policy");
                                }
                                if (z2) {
                                    AbstractC9121xx0.a.remove(r7);
                                }
                                return jSONObject2;
                            }
                            c1970Sy0.R = r16;
                            c1970Sy0.S = r7;
                            c1970Sy0.T = str8;
                            c1970Sy0.U = c6578oS1;
                            c1970Sy0.V = null;
                            c1970Sy0.W = null;
                            c1970Sy0.X = null;
                            c1970Sy0.Y = null;
                            c1970Sy0.Z = z2;
                            c1970Sy0.e0 = 9;
                            objJ = r16.j(str7, c1970Sy0);
                            if (objJ == xu) {
                                return xu;
                            }
                            r111 = r16;
                            ?? r318 = r7;
                            c6578oS4 = c6578oS1;
                            str17 = str8;
                            r1 = r318;
                            obj6 = objJ;
                            r27 = z2;
                            xu7 = xu;
                            jSONObjectN = (JSONObject) obj6;
                            if (c6578oS4.d) {
                                executorC8203uX2 = AbstractC5651l00.b;
                                c2282Vy0 = new C2282Vy0(r111, str17, null);
                                c1970Sy0.R = r111;
                                c1970Sy0.S = r1;
                                c1970Sy0.T = str17;
                                c1970Sy0.U = c6578oS4;
                                c1970Sy0.V = jSONObjectN;
                                c1970Sy0.Z = r27;
                                c1970Sy0.e0 = 10;
                                if (AbstractC5030if3.h(executorC8203uX2, c2282Vy0, c1970Sy0) == xu7) {
                                    return xu7;
                                }
                                r21 = r1;
                                str18 = str17;
                                jSONObject4 = jSONObjectN;
                                r22 = r27;
                                r113 = r111;
                                xu9 = xu7;
                                jSONObjectN = jSONObject4;
                                str17 = str18;
                                c6578oS5 = c6578oS4;
                                r20 = r21;
                                r4 = r22;
                                r112 = r113;
                                xu8 = xu9;
                            } else {
                                c6578oS5 = c6578oS4;
                                r20 = r1;
                                r4 = r27;
                                r112 = r111;
                                xu8 = xu7;
                            }
                            r24 = r4;
                            r23 = r20;
                            r114 = r112;
                            if (c6578oS5.e) {
                                executorC8203uX3 = AbstractC5651l00.b;
                                c2386Wy0 = new C2386Wy0(r112, str17, null);
                                c1970Sy0.R = r112;
                                c1970Sy0.S = r20;
                                c1970Sy0.T = c6578oS5;
                                c1970Sy0.U = jSONObjectN;
                                c1970Sy0.V = null;
                                c1970Sy0.Z = r4;
                                c1970Sy0.e0 = 11;
                                if (AbstractC5030if3.h(executorC8203uX3, c2386Wy0, c1970Sy0) == xu8) {
                                    return xu8;
                                }
                                jSONObject5 = jSONObjectN;
                                r5 = r112;
                                r26 = r4;
                                r25 = r20;
                                jSONObjectN = jSONObject5;
                                r114 = r5;
                                r24 = r26;
                                r23 = r25;
                            }
                            if (c6578oS5.f.length() > 0) {
                                string2 = c6578oS5.b;
                            } else {
                                string2 = c6578oS5.b;
                            }
                            if (string2.length() == 0) {
                                r114.getClass();
                                jSONObjectN = n(string2, jSONObjectN);
                            }
                            if (r24 != 0) {
                                AbstractC9121xx0.a.remove(r23);
                            }
                            return jSONObjectN;
                        } catch (Throwable th8) {
                            th = th8;
                            r27 = z;
                            r28 = r8;
                        }
                        break;
                    case 3:
                        long j4 = c1970Sy0.a0;
                        boolean z9 = c1970Sy0.Z;
                        String str31 = c1970Sy0.W;
                        abstractC5506kS2 = (AbstractC5506kS1) c1970Sy0.V;
                        String str32 = (String) c1970Sy0.U;
                        c2296Wb4 = (C2296Wb2) c1970Sy0.T;
                        String str33 = (String) c1970Sy0.S;
                        c5646kz2 = (C5646kz0) c1970Sy0.R;
                        try {
                            Gg3.i(obj7);
                            str5 = str33;
                            string = str31;
                            j = j4;
                            z = z9;
                            obj2 = obj7;
                            r14 = str32;
                            j2 = j;
                            C6846pS1 c6846pS5 = (C6846pS1) obj2;
                            c6578oS1D = C7114qS1.d(abstractC5506kS2, c6846pS5, j2, false, 24);
                            str6 = "message";
                            if (c6578oS1D.a == 1) {
                            }
                            abstractC5506kS3 = abstractC5506kS2;
                            str7 = str5;
                            str8 = string;
                            z2 = z;
                            r7 = r14;
                            r16 = c5646kz2;
                            c6578oS1 = c6578oS1D;
                            xu = xu10;
                            if (z2) {
                                c1970Sy0.R = r16;
                                c1970Sy0.S = str7;
                                c1970Sy0.T = c2296Wb4;
                                c1970Sy0.U = r7;
                                c1970Sy0.V = abstractC5506kS3;
                                c1970Sy0.W = str8;
                                c1970Sy0.X = c6578oS1;
                                c1970Sy0.Y = null;
                                c1970Sy0.Z = z2;
                                c1970Sy0.e0 = 8;
                                if (r16.t(r7, abstractC5506kS3, c1970Sy0) == xu) {
                                    return xu;
                                }
                                ?? r319 = r7;
                                str11 = str8;
                                abstractC5506kS4 = abstractC5506kS3;
                                r9 = r319;
                                z2 = z2;
                                xu = xu;
                                r16 = r16;
                                ?? r3110 = r9;
                                abstractC5506kS3 = abstractC5506kS4;
                                str8 = str11;
                                r7 = r3110;
                            }
                            if (c6578oS1.a == 3) {
                                if (abstractC5506kS3 instanceof C4436gS1) {
                                    if (((C4436gS1) abstractC5506kS3).b > 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (z7) {
                                        C8770wd3.a0 = new C7082qK1(str7, c2296Wb4.a(), System.currentTimeMillis(), C4133fJ2.b.get(), ((C4436gS1) abstractC5506kS3).b, ((C4436gS1) abstractC5506kS3).c);
                                        ZoneId zoneId9 = C7114qS1.a;
                                        int i8 = ((C4436gS1) abstractC5506kS3).b;
                                        i2 = ((C4436gS1) abstractC5506kS3).c;
                                        if (i2 > 0) {
                                            strG = AbstractC1329Mu.g("is hafte ki ", i2, " premium photos me se");
                                        } else {
                                            strG = "premium photos me se";
                                        }
                                        String strI6 = AbstractC0094Ax.i("Ye photo normal tareeke se NAHI bani (wahan mana ho gayi). Premium tareeke se ban sakti hai. User se POOCHO: 'Ye premium tareeke se bana doon? Tumhari ", strG, " 1 kategi (", i8, " bachi hain).' Wo haan bole tabhi generate_image ko premium=true ke saath bulao (wahi photo). Na bole to mat banao. Khud se dobara mat bhejo. Photo abhi NAHI bani.");
                                        jSONObject3 = new JSONObject();
                                        jSONObject3.put(str21, false);
                                        jSONObject3.put(str6, strI6);
                                        if (!AbstractC8011tn2.o("needs_input")) {
                                            jSONObject3.put(str20, "needs_input");
                                        }
                                        if (z2) {
                                            AbstractC9121xx0.a.remove(r7);
                                        }
                                        return jSONObject3;
                                    }
                                }
                                String str212 = c6578oS1.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put(str21, false);
                                jSONObject2.put(str6, str212);
                                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                    jSONObject2.put(str20, "blocked_by_policy");
                                }
                                if (z2) {
                                    AbstractC9121xx0.a.remove(r7);
                                }
                                return jSONObject2;
                            }
                            c1970Sy0.R = r16;
                            c1970Sy0.S = r7;
                            c1970Sy0.T = str8;
                            c1970Sy0.U = c6578oS1;
                            c1970Sy0.V = null;
                            c1970Sy0.W = null;
                            c1970Sy0.X = null;
                            c1970Sy0.Y = null;
                            c1970Sy0.Z = z2;
                            c1970Sy0.e0 = 9;
                            objJ = r16.j(str7, c1970Sy0);
                            if (objJ == xu) {
                                return xu;
                            }
                            r111 = r16;
                            ?? r3111 = r7;
                            c6578oS4 = c6578oS1;
                            str17 = str8;
                            r1 = r3111;
                            obj6 = objJ;
                            r27 = z2;
                            xu7 = xu;
                            jSONObjectN = (JSONObject) obj6;
                            if (c6578oS4.d) {
                                executorC8203uX2 = AbstractC5651l00.b;
                                c2282Vy0 = new C2282Vy0(r111, str17, null);
                                c1970Sy0.R = r111;
                                c1970Sy0.S = r1;
                                c1970Sy0.T = str17;
                                c1970Sy0.U = c6578oS4;
                                c1970Sy0.V = jSONObjectN;
                                c1970Sy0.Z = r27;
                                c1970Sy0.e0 = 10;
                                if (AbstractC5030if3.h(executorC8203uX2, c2282Vy0, c1970Sy0) == xu7) {
                                    return xu7;
                                }
                                r21 = r1;
                                str18 = str17;
                                jSONObject4 = jSONObjectN;
                                r22 = r27;
                                r113 = r111;
                                xu9 = xu7;
                                jSONObjectN = jSONObject4;
                                str17 = str18;
                                c6578oS5 = c6578oS4;
                                r20 = r21;
                                r4 = r22;
                                r112 = r113;
                                xu8 = xu9;
                            } else {
                                c6578oS5 = c6578oS4;
                                r20 = r1;
                                r4 = r27;
                                r112 = r111;
                                xu8 = xu7;
                            }
                            r24 = r4;
                            r23 = r20;
                            r114 = r112;
                            if (c6578oS5.e) {
                                executorC8203uX3 = AbstractC5651l00.b;
                                c2386Wy0 = new C2386Wy0(r112, str17, null);
                                c1970Sy0.R = r112;
                                c1970Sy0.S = r20;
                                c1970Sy0.T = c6578oS5;
                                c1970Sy0.U = jSONObjectN;
                                c1970Sy0.V = null;
                                c1970Sy0.Z = r4;
                                c1970Sy0.e0 = 11;
                                if (AbstractC5030if3.h(executorC8203uX3, c2386Wy0, c1970Sy0) == xu8) {
                                    return xu8;
                                }
                                jSONObject5 = jSONObjectN;
                                r5 = r112;
                                r26 = r4;
                                r25 = r20;
                                jSONObjectN = jSONObject5;
                                r114 = r5;
                                r24 = r26;
                                r23 = r25;
                            }
                            if (c6578oS5.f.length() > 0) {
                                string2 = c6578oS5.b;
                            } else {
                                string2 = c6578oS5.b;
                            }
                            if (string2.length() == 0) {
                                r114.getClass();
                                jSONObjectN = n(string2, jSONObjectN);
                            }
                            if (r24 != 0) {
                                AbstractC9121xx0.a.remove(r23);
                            }
                            return jSONObjectN;
                        } catch (Throwable th9) {
                            th = th9;
                            r27 = z9;
                            r15 = str32;
                            r28 = r15;
                            if (r27 != 0) {
                                AbstractC9121xx0.a.remove(r28);
                            }
                            throw th;
                        }
                    case 4:
                        long j5 = c1970Sy0.a0;
                        boolean z10 = c1970Sy0.Z;
                        C6578oS1 c6578oS6 = c1970Sy0.Y;
                        C6846pS1 c6846pS6 = (C6846pS1) c1970Sy0.X;
                        String str34 = c1970Sy0.W;
                        AbstractC5506kS1 abstractC5506kS5 = (AbstractC5506kS1) c1970Sy0.V;
                        String str35 = (String) c1970Sy0.U;
                        C2296Wb2 c2296Wb9 = (C2296Wb2) c1970Sy0.T;
                        String str36 = (String) c1970Sy0.S;
                        C5646kz0 c5646kz4 = (C5646kz0) c1970Sy0.R;
                        try {
                            Gg3.i(obj7);
                            c5646kz3 = c5646kz4;
                            j3 = j5;
                            c6846pS1 = c6846pS6;
                            str20 = "_reason";
                            str6 = "message";
                            str9 = str34;
                            r28 = str35;
                            c2296Wb5 = c2296Wb9;
                            r17 = "";
                            xu2 = xu10;
                            r27 = z10;
                            abstractC5506kS3 = abstractC5506kS5;
                            str10 = str36;
                            str19 = " ";
                            c6578oS1D = c6578oS6;
                            obj3 = obj7;
                            r6 = xu10;
                            bArr = (byte[]) obj3;
                            if (bArr == null) {
                                XU xu13 = xu2;
                                c6578oS2 = c6578oS1D;
                                r36 = r27;
                                C7246qx0 c7246qx1 = new C7246qx0(str10, c2296Wb5.b, c2296Wb5.c, c2296Wb5.d, "relay", ((C4168fS1) abstractC5506kS3).d, r28, ((C4168fS1) abstractC5506kS3).e);
                                ExecutorC8203uX executorC8203uX11 = AbstractC5651l00.b;
                                C2698Zy0 c2698Zy1 = new C2698Zy0(c5646kz3, str10, bArr, c7246qx1, null);
                                c1970Sy0.R = c5646kz3;
                                c1970Sy0.S = str10;
                                c1970Sy0.T = c2296Wb5;
                                c1970Sy0.U = r28;
                                c1970Sy0.V = abstractC5506kS3;
                                c1970Sy0.W = str9;
                                c1970Sy0.X = c6578oS2;
                                c1970Sy0.Y = null;
                                c1970Sy0.Z = r36;
                                c1970Sy0.e0 = 5;
                                objH3 = AbstractC5030if3.h(executorC8203uX11, c2698Zy1, c1970Sy0);
                                xu3 = xu13;
                                if (objH3 == xu3) {
                                    return xu3;
                                }
                                c2296Wb6 = c2296Wb5;
                                z3 = r36 == true ? 1 : 0;
                                str12 = str9;
                                c6578oS3 = c6578oS2;
                                obj4 = objH3;
                                r10 = r28;
                                xu4 = xu3;
                                r18 = r17;
                                str13 = (String) obj4;
                                if (str13 == null) {
                                    if (z3) {
                                        str15 = "Image ban gayi thi par gallery me save nahi hui.";
                                    } else {
                                        str15 = "Image ban gayi thi par gallery me save nahi hui.";
                                    }
                                    jSONObject = new JSONObject();
                                    jSONObject.put(str21, false);
                                    jSONObject.put(str6, str15);
                                    if (!AbstractC8011tn2.o("error")) {
                                        jSONObject.put(str20, "error");
                                    }
                                    if (z3) {
                                        AbstractC9121xx0.a.remove(r10);
                                    }
                                    return jSONObject;
                                }
                                C6446ny0.a.b(str13, str10, c2296Wb6);
                                r12 = r10;
                                xu5 = xu4;
                                r19 = r18;
                                if (c6578oS3.c) {
                                    executorC8203uX = AbstractC5651l00.b;
                                    c2178Uy0 = new C2178Uy0(c5646kz3, str12, null);
                                    c1970Sy0.R = c5646kz3;
                                    c1970Sy0.S = c2296Wb6;
                                    c1970Sy0.T = r10;
                                    c1970Sy0.U = c6578oS3;
                                    c1970Sy0.V = str13;
                                    c1970Sy0.W = null;
                                    c1970Sy0.X = null;
                                    c1970Sy0.Z = z3;
                                    c1970Sy0.e0 = 6;
                                    if (AbstractC5030if3.h(executorC8203uX, c2178Uy0, c1970Sy0) == xu4) {
                                        return xu4;
                                    }
                                    str14 = str13;
                                    r11 = r10;
                                    z4 = z3 ? 1 : 0;
                                    xu6 = xu4;
                                    r110 = r18;
                                    str13 = str14;
                                    z3 = z4;
                                    r12 = r11;
                                    xu5 = xu6;
                                    r19 = r110;
                                }
                                c7854tC2 = C7854tC2.a;
                                ZoneId zoneId10 = C7114qS1.a;
                                String str213 = c2296Wb6.b;
                                String strA3 = c2296Wb6.a();
                                str16 = c6578oS3.b;
                                if (str16.length() > 0) {
                                    Concat = str19.concat(str16);
                                } else {
                                    Concat = r19;
                                }
                                strI = AbstractC1329Mu.i(Concat, " Path: ", str13, AbstractC0094Ax.n("Image ban gayi aur gallery me save ho gayi - ", str213, ", ", strA3, "."));
                                c1970Sy0.R = r12;
                                c1970Sy0.S = c7854tC2;
                                c1970Sy0.T = strI;
                                c1970Sy0.U = null;
                                c1970Sy0.V = null;
                                c1970Sy0.W = null;
                                c1970Sy0.X = null;
                                c1970Sy0.Z = z3;
                                z5 = true;
                                c1970Sy0.b0 = 1;
                                c1970Sy0.e0 = 7;
                                objU = c5646kz3.u(str13, c1970Sy0);
                                if (objU == xu5) {
                                    return xu5;
                                }
                                i = 1;
                                obj5 = objU;
                                r13 = r12;
                                if (i != 0) {
                                    z6 = z5;
                                } else {
                                    z6 = false;
                                }
                                JSONObject jSONObjectC2 = C7854tC2.c(c7854tC2, z6, strI + obj5);
                                if (z3) {
                                    AbstractC9121xx0.a.remove(r13);
                                }
                                return jSONObjectC2;
                            }
                            ?? r210 = r27;
                            String str214 = str19;
                            String str215 = str20;
                            str6 = str6;
                            str21 = str21;
                            C6578oS1 c6578oS1D3 = C7114qS1.d(new C2830aS1("not a picture"), c6846pS1, j3, false, 24);
                            z2 = r210 == true ? 1 : 0;
                            str20 = str215;
                            String str216 = str10;
                            c2296Wb4 = c2296Wb5;
                            c6578oS1 = c6578oS1D3;
                            r16 = c5646kz3;
                            str8 = str9;
                            str19 = str214;
                            str7 = str216;
                            r7 = r28;
                            xu = xu2;
                            if (z2) {
                                c1970Sy0.R = r16;
                                c1970Sy0.S = str7;
                                c1970Sy0.T = c2296Wb4;
                                c1970Sy0.U = r7;
                                c1970Sy0.V = abstractC5506kS3;
                                c1970Sy0.W = str8;
                                c1970Sy0.X = c6578oS1;
                                c1970Sy0.Y = null;
                                c1970Sy0.Z = z2;
                                c1970Sy0.e0 = 8;
                                if (r16.t(r7, abstractC5506kS3, c1970Sy0) == xu) {
                                    return xu;
                                }
                                ?? r3112 = r7;
                                str11 = str8;
                                abstractC5506kS4 = abstractC5506kS3;
                                r9 = r3112;
                                z2 = z2;
                                xu = xu;
                                r16 = r16;
                                ?? r3113 = r9;
                                abstractC5506kS3 = abstractC5506kS4;
                                str8 = str11;
                                r7 = r3113;
                            }
                            if (c6578oS1.a == 3) {
                                if (abstractC5506kS3 instanceof C4436gS1) {
                                    if (((C4436gS1) abstractC5506kS3).b > 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (z7) {
                                        C8770wd3.a0 = new C7082qK1(str7, c2296Wb4.a(), System.currentTimeMillis(), C4133fJ2.b.get(), ((C4436gS1) abstractC5506kS3).b, ((C4436gS1) abstractC5506kS3).c);
                                        ZoneId zoneId11 = C7114qS1.a;
                                        int i9 = ((C4436gS1) abstractC5506kS3).b;
                                        i2 = ((C4436gS1) abstractC5506kS3).c;
                                        if (i2 > 0) {
                                            strG = AbstractC1329Mu.g("is hafte ki ", i2, " premium photos me se");
                                        } else {
                                            strG = "premium photos me se";
                                        }
                                        String strI7 = AbstractC0094Ax.i("Ye photo normal tareeke se NAHI bani (wahan mana ho gayi). Premium tareeke se ban sakti hai. User se POOCHO: 'Ye premium tareeke se bana doon? Tumhari ", strG, " 1 kategi (", i9, " bachi hain).' Wo haan bole tabhi generate_image ko premium=true ke saath bulao (wahi photo). Na bole to mat banao. Khud se dobara mat bhejo. Photo abhi NAHI bani.");
                                        jSONObject3 = new JSONObject();
                                        jSONObject3.put(str21, false);
                                        jSONObject3.put(str6, strI7);
                                        if (!AbstractC8011tn2.o("needs_input")) {
                                            jSONObject3.put(str20, "needs_input");
                                        }
                                        if (z2) {
                                            AbstractC9121xx0.a.remove(r7);
                                        }
                                        return jSONObject3;
                                    }
                                }
                                String str217 = c6578oS1.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put(str21, false);
                                jSONObject2.put(str6, str217);
                                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                    jSONObject2.put(str20, "blocked_by_policy");
                                }
                                if (z2) {
                                    AbstractC9121xx0.a.remove(r7);
                                }
                                return jSONObject2;
                            }
                            c1970Sy0.R = r16;
                            c1970Sy0.S = r7;
                            c1970Sy0.T = str8;
                            c1970Sy0.U = c6578oS1;
                            c1970Sy0.V = null;
                            c1970Sy0.W = null;
                            c1970Sy0.X = null;
                            c1970Sy0.Y = null;
                            c1970Sy0.Z = z2;
                            c1970Sy0.e0 = 9;
                            objJ = r16.j(str7, c1970Sy0);
                            if (objJ == xu) {
                                return xu;
                            }
                            r111 = r16;
                            ?? r3114 = r7;
                            c6578oS4 = c6578oS1;
                            str17 = str8;
                            r1 = r3114;
                            obj6 = objJ;
                            r27 = z2;
                            xu7 = xu;
                            jSONObjectN = (JSONObject) obj6;
                            if (c6578oS4.d) {
                                executorC8203uX2 = AbstractC5651l00.b;
                                c2282Vy0 = new C2282Vy0(r111, str17, null);
                                c1970Sy0.R = r111;
                                c1970Sy0.S = r1;
                                c1970Sy0.T = str17;
                                c1970Sy0.U = c6578oS4;
                                c1970Sy0.V = jSONObjectN;
                                c1970Sy0.Z = r27;
                                c1970Sy0.e0 = 10;
                                if (AbstractC5030if3.h(executorC8203uX2, c2282Vy0, c1970Sy0) == xu7) {
                                    return xu7;
                                }
                                r21 = r1;
                                str18 = str17;
                                jSONObject4 = jSONObjectN;
                                r22 = r27;
                                r113 = r111;
                                xu9 = xu7;
                                jSONObjectN = jSONObject4;
                                str17 = str18;
                                c6578oS5 = c6578oS4;
                                r20 = r21;
                                r4 = r22;
                                r112 = r113;
                                xu8 = xu9;
                            } else {
                                c6578oS5 = c6578oS4;
                                r20 = r1;
                                r4 = r27;
                                r112 = r111;
                                xu8 = xu7;
                            }
                            r24 = r4;
                            r23 = r20;
                            r114 = r112;
                            if (c6578oS5.e) {
                                executorC8203uX3 = AbstractC5651l00.b;
                                c2386Wy0 = new C2386Wy0(r112, str17, null);
                                c1970Sy0.R = r112;
                                c1970Sy0.S = r20;
                                c1970Sy0.T = c6578oS5;
                                c1970Sy0.U = jSONObjectN;
                                c1970Sy0.V = null;
                                c1970Sy0.Z = r4;
                                c1970Sy0.e0 = 11;
                                if (AbstractC5030if3.h(executorC8203uX3, c2386Wy0, c1970Sy0) == xu8) {
                                    return xu8;
                                }
                                jSONObject5 = jSONObjectN;
                                r5 = r112;
                                r26 = r4;
                                r25 = r20;
                                jSONObjectN = jSONObject5;
                                r114 = r5;
                                r24 = r26;
                                r23 = r25;
                            }
                            if (c6578oS5.f.length() > 0) {
                                string2 = c6578oS5.b;
                            } else {
                                string2 = c6578oS5.b;
                            }
                            if (string2.length() == 0) {
                                r114.getClass();
                                jSONObjectN = n(string2, jSONObjectN);
                            }
                            if (r24 != 0) {
                                AbstractC9121xx0.a.remove(r23);
                            }
                            return jSONObjectN;
                        } catch (Throwable th10) {
                            th = th10;
                            r27 = z10;
                            r28 = str35;
                        }
                        if (r27 != 0) {
                            AbstractC9121xx0.a.remove(r28);
                        }
                        throw th;
                    case 5:
                        boolean z11 = c1970Sy0.Z;
                        C6578oS1 c6578oS7 = (C6578oS1) c1970Sy0.X;
                        String str37 = c1970Sy0.W;
                        abstractC5506kS3 = (AbstractC5506kS1) c1970Sy0.V;
                        String str38 = (String) c1970Sy0.U;
                        C2296Wb2 c2296Wb10 = (C2296Wb2) c1970Sy0.T;
                        str10 = (String) c1970Sy0.S;
                        C5646kz0 c5646kz5 = (C5646kz0) c1970Sy0.R;
                        try {
                            Gg3.i(obj7);
                            c5646kz3 = c5646kz5;
                            str19 = " ";
                            r18 = "";
                            z3 = z11;
                            str12 = str37;
                            r10 = str38;
                            str20 = "_reason";
                            str6 = "message";
                            str21 = "success";
                            c2296Wb6 = c2296Wb10;
                            c6578oS3 = c6578oS7;
                            xu4 = xu10;
                            obj4 = obj7;
                            str13 = (String) obj4;
                            if (str13 == null) {
                                if (z3) {
                                    str15 = "Image ban gayi thi par gallery me save nahi hui.";
                                } else {
                                    str15 = "Image ban gayi thi par gallery me save nahi hui.";
                                }
                                jSONObject = new JSONObject();
                                jSONObject.put(str21, false);
                                jSONObject.put(str6, str15);
                                if (!AbstractC8011tn2.o("error")) {
                                    jSONObject.put(str20, "error");
                                }
                                if (z3) {
                                    AbstractC9121xx0.a.remove(r10);
                                }
                                return jSONObject;
                            }
                            C6446ny0.a.b(str13, str10, c2296Wb6);
                            r12 = r10;
                            xu5 = xu4;
                            r19 = r18;
                            if (c6578oS3.c) {
                                executorC8203uX = AbstractC5651l00.b;
                                c2178Uy0 = new C2178Uy0(c5646kz3, str12, null);
                                c1970Sy0.R = c5646kz3;
                                c1970Sy0.S = c2296Wb6;
                                c1970Sy0.T = r10;
                                c1970Sy0.U = c6578oS3;
                                c1970Sy0.V = str13;
                                c1970Sy0.W = null;
                                c1970Sy0.X = null;
                                c1970Sy0.Z = z3;
                                c1970Sy0.e0 = 6;
                                if (AbstractC5030if3.h(executorC8203uX, c2178Uy0, c1970Sy0) == xu4) {
                                    return xu4;
                                }
                                str14 = str13;
                                r11 = r10;
                                z4 = z3 ? 1 : 0;
                                xu6 = xu4;
                                r110 = r18;
                                str13 = str14;
                                z3 = z4;
                                r12 = r11;
                                xu5 = xu6;
                                r19 = r110;
                            }
                            c7854tC2 = C7854tC2.a;
                            ZoneId zoneId12 = C7114qS1.a;
                            String str218 = c2296Wb6.b;
                            String strA4 = c2296Wb6.a();
                            str16 = c6578oS3.b;
                            if (str16.length() > 0) {
                                Concat = str19.concat(str16);
                            } else {
                                Concat = r19;
                            }
                            strI = AbstractC1329Mu.i(Concat, " Path: ", str13, AbstractC0094Ax.n("Image ban gayi aur gallery me save ho gayi - ", str218, ", ", strA4, "."));
                            c1970Sy0.R = r12;
                            c1970Sy0.S = c7854tC2;
                            c1970Sy0.T = strI;
                            c1970Sy0.U = null;
                            c1970Sy0.V = null;
                            c1970Sy0.W = null;
                            c1970Sy0.X = null;
                            c1970Sy0.Z = z3;
                            z5 = true;
                            c1970Sy0.b0 = 1;
                            c1970Sy0.e0 = 7;
                            objU = c5646kz3.u(str13, c1970Sy0);
                            if (objU == xu5) {
                                return xu5;
                            }
                            i = 1;
                            obj5 = objU;
                            r13 = r12;
                            if (i != 0) {
                                z6 = z5;
                            } else {
                                z6 = false;
                            }
                            JSONObject jSONObjectC3 = C7854tC2.c(c7854tC2, z6, strI + obj5);
                            if (z3) {
                                AbstractC9121xx0.a.remove(r13);
                            }
                            return jSONObjectC3;
                        } catch (Throwable th11) {
                            th = th11;
                            r27 = z11;
                            r28 = str38;
                        }
                        break;
                    case 6:
                        z4 = c1970Sy0.Z;
                        str14 = (String) c1970Sy0.V;
                        c6578oS3 = (C6578oS1) c1970Sy0.U;
                        String str39 = (String) c1970Sy0.T;
                        c2296Wb6 = (C2296Wb2) c1970Sy0.S;
                        C5646kz0 c5646kz6 = (C5646kz0) c1970Sy0.R;
                        try {
                            Gg3.i(obj7);
                            str19 = " ";
                            r110 = "";
                            c5646kz3 = c5646kz6;
                            xu6 = xu10;
                            r11 = str39;
                            str13 = str14;
                            z3 = z4;
                            r12 = r11;
                            xu5 = xu6;
                            r19 = r110;
                            c7854tC2 = C7854tC2.a;
                            ZoneId zoneId13 = C7114qS1.a;
                            String str219 = c2296Wb6.b;
                            String strA5 = c2296Wb6.a();
                            str16 = c6578oS3.b;
                            if (str16.length() > 0) {
                                Concat = str19.concat(str16);
                            } else {
                                Concat = r19;
                            }
                            strI = AbstractC1329Mu.i(Concat, " Path: ", str13, AbstractC0094Ax.n("Image ban gayi aur gallery me save ho gayi - ", str219, ", ", strA5, "."));
                            c1970Sy0.R = r12;
                            c1970Sy0.S = c7854tC2;
                            c1970Sy0.T = strI;
                            c1970Sy0.U = null;
                            c1970Sy0.V = null;
                            c1970Sy0.W = null;
                            c1970Sy0.X = null;
                            c1970Sy0.Z = z3;
                            z5 = true;
                            c1970Sy0.b0 = 1;
                            c1970Sy0.e0 = 7;
                            objU = c5646kz3.u(str13, c1970Sy0);
                            if (objU == xu5) {
                                return xu5;
                            }
                            i = 1;
                            obj5 = objU;
                            r13 = r12;
                            if (i != 0) {
                                z6 = z5;
                            } else {
                                z6 = false;
                            }
                            JSONObject jSONObjectC4 = C7854tC2.c(c7854tC2, z6, strI + obj5);
                            if (z3) {
                                AbstractC9121xx0.a.remove(r13);
                            }
                            return jSONObjectC4;
                        } catch (Throwable th12) {
                            th = th12;
                            r27 = z4 ? 1 : 0;
                            r28 = str39;
                            if (r27 != 0) {
                                AbstractC9121xx0.a.remove(r28);
                            }
                            throw th;
                        }
                    case 7:
                        i = c1970Sy0.b0;
                        z3 = c1970Sy0.Z;
                        strI = (String) c1970Sy0.T;
                        c7854tC2 = (C7854tC2) c1970Sy0.S;
                        String str40 = (String) c1970Sy0.R;
                        Gg3.i(obj7);
                        z5 = true;
                        obj5 = obj7;
                        r13 = str40;
                        if (i != 0) {
                            z6 = z5;
                        } else {
                            z6 = false;
                        }
                        JSONObject jSONObjectC5 = C7854tC2.c(c7854tC2, z6, strI + obj5);
                        if (z3) {
                            AbstractC9121xx0.a.remove(r13);
                        }
                        return jSONObjectC5;
                    case 8:
                        boolean z12 = c1970Sy0.Z;
                        c6578oS1 = (C6578oS1) c1970Sy0.X;
                        str11 = c1970Sy0.W;
                        AbstractC5506kS1 abstractC5506kS6 = (AbstractC5506kS1) c1970Sy0.V;
                        String str41 = (String) c1970Sy0.U;
                        C2296Wb2 c2296Wb11 = (C2296Wb2) c1970Sy0.T;
                        str7 = (String) c1970Sy0.S;
                        C5646kz0 c5646kz7 = (C5646kz0) c1970Sy0.R;
                        Gg3.i(obj7);
                        ((OU1) obj7).getClass();
                        abstractC5506kS4 = abstractC5506kS6;
                        c2296Wb4 = c2296Wb11;
                        str19 = " ";
                        xu = xu10;
                        str20 = "_reason";
                        str6 = "message";
                        str21 = "success";
                        z2 = z12;
                        r9 = str41;
                        r16 = c5646kz7;
                        ?? r3115 = r9;
                        abstractC5506kS3 = abstractC5506kS4;
                        str8 = str11;
                        r7 = r3115;
                        if (c6578oS1.a == 3) {
                            if (abstractC5506kS3 instanceof C4436gS1) {
                                if (((C4436gS1) abstractC5506kS3).b > 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (z7) {
                                    C8770wd3.a0 = new C7082qK1(str7, c2296Wb4.a(), System.currentTimeMillis(), C4133fJ2.b.get(), ((C4436gS1) abstractC5506kS3).b, ((C4436gS1) abstractC5506kS3).c);
                                    ZoneId zoneId14 = C7114qS1.a;
                                    int i10 = ((C4436gS1) abstractC5506kS3).b;
                                    i2 = ((C4436gS1) abstractC5506kS3).c;
                                    if (i2 > 0) {
                                        strG = AbstractC1329Mu.g("is hafte ki ", i2, " premium photos me se");
                                    } else {
                                        strG = "premium photos me se";
                                    }
                                    String strI8 = AbstractC0094Ax.i("Ye photo normal tareeke se NAHI bani (wahan mana ho gayi). Premium tareeke se ban sakti hai. User se POOCHO: 'Ye premium tareeke se bana doon? Tumhari ", strG, " 1 kategi (", i10, " bachi hain).' Wo haan bole tabhi generate_image ko premium=true ke saath bulao (wahi photo). Na bole to mat banao. Khud se dobara mat bhejo. Photo abhi NAHI bani.");
                                    jSONObject3 = new JSONObject();
                                    jSONObject3.put(str21, false);
                                    jSONObject3.put(str6, strI8);
                                    if (!AbstractC8011tn2.o("needs_input")) {
                                        jSONObject3.put(str20, "needs_input");
                                    }
                                    if (z2) {
                                        AbstractC9121xx0.a.remove(r7);
                                    }
                                    return jSONObject3;
                                }
                            }
                            String str2110 = c6578oS1.b;
                            jSONObject2 = new JSONObject();
                            jSONObject2.put(str21, false);
                            jSONObject2.put(str6, str2110);
                            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                jSONObject2.put(str20, "blocked_by_policy");
                            }
                            if (z2) {
                                AbstractC9121xx0.a.remove(r7);
                            }
                            return jSONObject2;
                        }
                        c1970Sy0.R = r16;
                        c1970Sy0.S = r7;
                        c1970Sy0.T = str8;
                        c1970Sy0.U = c6578oS1;
                        c1970Sy0.V = null;
                        c1970Sy0.W = null;
                        c1970Sy0.X = null;
                        c1970Sy0.Y = null;
                        c1970Sy0.Z = z2;
                        c1970Sy0.e0 = 9;
                        objJ = r16.j(str7, c1970Sy0);
                        if (objJ == xu) {
                            return xu;
                        }
                        r111 = r16;
                        ?? r3116 = r7;
                        c6578oS4 = c6578oS1;
                        str17 = str8;
                        r1 = r3116;
                        obj6 = objJ;
                        r27 = z2;
                        xu7 = xu;
                        jSONObjectN = (JSONObject) obj6;
                        if (c6578oS4.d) {
                            executorC8203uX2 = AbstractC5651l00.b;
                            c2282Vy0 = new C2282Vy0(r111, str17, null);
                            c1970Sy0.R = r111;
                            c1970Sy0.S = r1;
                            c1970Sy0.T = str17;
                            c1970Sy0.U = c6578oS4;
                            c1970Sy0.V = jSONObjectN;
                            c1970Sy0.Z = r27;
                            c1970Sy0.e0 = 10;
                            if (AbstractC5030if3.h(executorC8203uX2, c2282Vy0, c1970Sy0) == xu7) {
                                return xu7;
                            }
                            r21 = r1;
                            str18 = str17;
                            jSONObject4 = jSONObjectN;
                            r22 = r27;
                            r113 = r111;
                            xu9 = xu7;
                            jSONObjectN = jSONObject4;
                            str17 = str18;
                            c6578oS5 = c6578oS4;
                            r20 = r21;
                            r4 = r22;
                            r112 = r113;
                            xu8 = xu9;
                        } else {
                            c6578oS5 = c6578oS4;
                            r20 = r1;
                            r4 = r27;
                            r112 = r111;
                            xu8 = xu7;
                        }
                        r24 = r4;
                        r23 = r20;
                        r114 = r112;
                        if (c6578oS5.e) {
                            executorC8203uX3 = AbstractC5651l00.b;
                            c2386Wy0 = new C2386Wy0(r112, str17, null);
                            c1970Sy0.R = r112;
                            c1970Sy0.S = r20;
                            c1970Sy0.T = c6578oS5;
                            c1970Sy0.U = jSONObjectN;
                            c1970Sy0.V = null;
                            c1970Sy0.Z = r4;
                            c1970Sy0.e0 = 11;
                            if (AbstractC5030if3.h(executorC8203uX3, c2386Wy0, c1970Sy0) == xu8) {
                                return xu8;
                            }
                            jSONObject5 = jSONObjectN;
                            r5 = r112;
                            r26 = r4;
                            r25 = r20;
                            jSONObjectN = jSONObject5;
                            r114 = r5;
                            r24 = r26;
                            r23 = r25;
                        }
                        if (c6578oS5.f.length() > 0) {
                            string2 = c6578oS5.b;
                        } else {
                            string2 = c6578oS5.b;
                        }
                        if (string2.length() == 0) {
                            r114.getClass();
                            jSONObjectN = n(string2, jSONObjectN);
                        }
                        if (r24 != 0) {
                            AbstractC9121xx0.a.remove(r23);
                        }
                        return jSONObjectN;
                    case 9:
                        r27 = c1970Sy0.Z;
                        C6578oS1 c6578oS8 = (C6578oS1) c1970Sy0.U;
                        String str42 = (String) c1970Sy0.T;
                        r8 = (String) c1970Sy0.S;
                        C5646kz0 c5646kz8 = (C5646kz0) c1970Sy0.R;
                        try {
                            Gg3.i(obj7);
                            xu7 = xu10;
                            r1 = r8;
                            r111 = c5646kz8;
                            str21 = "success";
                            str19 = " ";
                            c6578oS4 = c6578oS8;
                            str17 = str42;
                            obj6 = obj7;
                            r27 = r27;
                            jSONObjectN = (JSONObject) obj6;
                            if (c6578oS4.d) {
                                executorC8203uX2 = AbstractC5651l00.b;
                                c2282Vy0 = new C2282Vy0(r111, str17, null);
                                c1970Sy0.R = r111;
                                c1970Sy0.S = r1;
                                c1970Sy0.T = str17;
                                c1970Sy0.U = c6578oS4;
                                c1970Sy0.V = jSONObjectN;
                                c1970Sy0.Z = r27;
                                c1970Sy0.e0 = 10;
                                if (AbstractC5030if3.h(executorC8203uX2, c2282Vy0, c1970Sy0) == xu7) {
                                    return xu7;
                                }
                                r21 = r1;
                                str18 = str17;
                                jSONObject4 = jSONObjectN;
                                r22 = r27;
                                r113 = r111;
                                xu9 = xu7;
                                jSONObjectN = jSONObject4;
                                str17 = str18;
                                c6578oS5 = c6578oS4;
                                r20 = r21;
                                r4 = r22;
                                r112 = r113;
                                xu8 = xu9;
                            } else {
                                c6578oS5 = c6578oS4;
                                r20 = r1;
                                r4 = r27;
                                r112 = r111;
                                xu8 = xu7;
                            }
                            r24 = r4;
                            r23 = r20;
                            r114 = r112;
                            if (c6578oS5.e) {
                                executorC8203uX3 = AbstractC5651l00.b;
                                c2386Wy0 = new C2386Wy0(r112, str17, null);
                                c1970Sy0.R = r112;
                                c1970Sy0.S = r20;
                                c1970Sy0.T = c6578oS5;
                                c1970Sy0.U = jSONObjectN;
                                c1970Sy0.V = null;
                                c1970Sy0.Z = r4;
                                c1970Sy0.e0 = 11;
                                if (AbstractC5030if3.h(executorC8203uX3, c2386Wy0, c1970Sy0) == xu8) {
                                    return xu8;
                                }
                                jSONObject5 = jSONObjectN;
                                r5 = r112;
                                r26 = r4;
                                r25 = r20;
                                jSONObjectN = jSONObject5;
                                r114 = r5;
                                r24 = r26;
                                r23 = r25;
                            }
                            if (c6578oS5.f.length() > 0) {
                                string2 = c6578oS5.b;
                            } else {
                                string2 = c6578oS5.b;
                            }
                            if (string2.length() == 0) {
                                r114.getClass();
                                jSONObjectN = n(string2, jSONObjectN);
                            }
                            if (r24 != 0) {
                                AbstractC9121xx0.a.remove(r23);
                            }
                            return jSONObjectN;
                        } catch (Throwable th13) {
                            th = th13;
                            r28 = r8;
                        }
                        break;
                    case 10:
                        boolean z13 = c1970Sy0.Z;
                        jSONObject4 = (JSONObject) c1970Sy0.V;
                        c6578oS4 = (C6578oS1) c1970Sy0.U;
                        String str43 = (String) c1970Sy0.T;
                        String str44 = (String) c1970Sy0.S;
                        C5646kz0 c5646kz9 = (C5646kz0) c1970Sy0.R;
                        Gg3.i(obj7);
                        xu9 = xu10;
                        str18 = str43;
                        str21 = "success";
                        str19 = " ";
                        r22 = z13;
                        r21 = str44;
                        r113 = c5646kz9;
                        jSONObjectN = jSONObject4;
                        str17 = str18;
                        c6578oS5 = c6578oS4;
                        r20 = r21;
                        r4 = r22;
                        r112 = r113;
                        xu8 = xu9;
                        r24 = r4;
                        r23 = r20;
                        r114 = r112;
                        if (c6578oS5.e) {
                            executorC8203uX3 = AbstractC5651l00.b;
                            c2386Wy0 = new C2386Wy0(r112, str17, null);
                            c1970Sy0.R = r112;
                            c1970Sy0.S = r20;
                            c1970Sy0.T = c6578oS5;
                            c1970Sy0.U = jSONObjectN;
                            c1970Sy0.V = null;
                            c1970Sy0.Z = r4;
                            c1970Sy0.e0 = 11;
                            if (AbstractC5030if3.h(executorC8203uX3, c2386Wy0, c1970Sy0) == xu8) {
                                return xu8;
                            }
                            jSONObject5 = jSONObjectN;
                            r5 = r112;
                            r26 = r4;
                            r25 = r20;
                            jSONObjectN = jSONObject5;
                            r114 = r5;
                            r24 = r26;
                            r23 = r25;
                        }
                        if (c6578oS5.f.length() > 0) {
                            string2 = c6578oS5.b;
                        } else {
                            string2 = c6578oS5.b;
                        }
                        if (string2.length() == 0) {
                            r114.getClass();
                            jSONObjectN = n(string2, jSONObjectN);
                        }
                        if (r24 != 0) {
                            AbstractC9121xx0.a.remove(r23);
                        }
                        return jSONObjectN;
                    case 11:
                        boolean z14 = c1970Sy0.Z;
                        jSONObject5 = (JSONObject) c1970Sy0.U;
                        c6578oS5 = (C6578oS1) c1970Sy0.T;
                        String str45 = (String) c1970Sy0.S;
                        C5646kz0 c5646kz10 = (C5646kz0) c1970Sy0.R;
                        Gg3.i(obj7);
                        str19 = " ";
                        str21 = "success";
                        r26 = z14;
                        r5 = c5646kz10;
                        r25 = str45;
                        jSONObjectN = jSONObject5;
                        r114 = r5;
                        r24 = r26;
                        r23 = r25;
                        if (c6578oS5.f.length() > 0) {
                            string2 = c6578oS5.b;
                        } else {
                            string2 = c6578oS5.b;
                        }
                        if (string2.length() == 0) {
                            r114.getClass();
                            jSONObjectN = n(string2, jSONObjectN);
                        }
                        if (r24 != 0) {
                            AbstractC9121xx0.a.remove(r23);
                        }
                        return jSONObjectN;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th14) {
                th = th14;
            }
        } catch (Throwable th15) {
            th = th15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:103:0x0408  */
    /* JADX WARN: Code duplicated, block: B:106:0x0430 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x0431  */
    /* JADX WARN: Code duplicated, block: B:112:0x043c  */
    /* JADX WARN: Code duplicated, block: B:117:0x048a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:118:0x048b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0495 A[Catch: all -> 0x00b9, TryCatch #2 {all -> 0x00b9, blocks: (B:145:0x051a, B:148:0x0524, B:150:0x052a, B:151:0x0548, B:154:0x054f, B:140:0x04f9, B:142:0x04fd, B:131:0x04ce, B:133:0x04d5, B:29:0x00aa, B:119:0x0490, B:121:0x0495, B:124:0x04ac, B:127:0x04b5, B:50:0x01a7), top: B:162:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:123:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:124:0x04ac A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:145:0x051a, B:148:0x0524, B:150:0x052a, B:151:0x0548, B:154:0x054f, B:140:0x04f9, B:142:0x04fd, B:131:0x04ce, B:133:0x04d5, B:29:0x00aa, B:119:0x0490, B:121:0x0495, B:124:0x04ac, B:127:0x04b5, B:50:0x01a7), top: B:162:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:127:0x04b5 A[Catch: all -> 0x00b9, TRY_ENTER, TryCatch #2 {all -> 0x00b9, blocks: (B:145:0x051a, B:148:0x0524, B:150:0x052a, B:151:0x0548, B:154:0x054f, B:140:0x04f9, B:142:0x04fd, B:131:0x04ce, B:133:0x04d5, B:29:0x00aa, B:119:0x0490, B:121:0x0495, B:124:0x04ac, B:127:0x04b5, B:50:0x01a7), top: B:162:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:129:0x04cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:130:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:133:0x04d5 A[Catch: all -> 0x00b9, TryCatch #2 {all -> 0x00b9, blocks: (B:145:0x051a, B:148:0x0524, B:150:0x052a, B:151:0x0548, B:154:0x054f, B:140:0x04f9, B:142:0x04fd, B:131:0x04ce, B:133:0x04d5, B:29:0x00aa, B:119:0x0490, B:121:0x0495, B:124:0x04ac, B:127:0x04b5, B:50:0x01a7), top: B:162:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:135:0x04f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:139:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:142:0x04fd A[Catch: all -> 0x00b9, TryCatch #2 {all -> 0x00b9, blocks: (B:145:0x051a, B:148:0x0524, B:150:0x052a, B:151:0x0548, B:154:0x054f, B:140:0x04f9, B:142:0x04fd, B:131:0x04ce, B:133:0x04d5, B:29:0x00aa, B:119:0x0490, B:121:0x0495, B:124:0x04ac, B:127:0x04b5, B:50:0x01a7), top: B:162:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0519 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:148:0x0524 A[Catch: all -> 0x00b9, TRY_ENTER, TryCatch #2 {all -> 0x00b9, blocks: (B:145:0x051a, B:148:0x0524, B:150:0x052a, B:151:0x0548, B:154:0x054f, B:140:0x04f9, B:142:0x04fd, B:131:0x04ce, B:133:0x04d5, B:29:0x00aa, B:119:0x0490, B:121:0x0495, B:124:0x04ac, B:127:0x04b5, B:50:0x01a7), top: B:162:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:153:0x054e  */
    /* JADX WARN: Code duplicated, block: B:154:0x054f A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:145:0x051a, B:148:0x0524, B:150:0x052a, B:151:0x0548, B:154:0x054f, B:140:0x04f9, B:142:0x04fd, B:131:0x04ce, B:133:0x04d5, B:29:0x00aa, B:119:0x0490, B:121:0x0495, B:124:0x04ac, B:127:0x04b5, B:50:0x01a7), top: B:162:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0278 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0279  */
    /* JADX WARN: Code duplicated, block: B:66:0x02c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x02e5 A[Catch: all -> 0x004f, TryCatch #6 {all -> 0x004f, blocks: (B:14:0x0047, B:34:0x00c2, B:76:0x0329, B:78:0x032d, B:113:0x0442, B:115:0x0469, B:68:0x02ce, B:70:0x02e5, B:72:0x02e9, B:53:0x01d6, B:64:0x027e, B:60:0x0259), top: B:162:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:78:0x032d A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #6 {all -> 0x004f, blocks: (B:14:0x0047, B:34:0x00c2, B:76:0x0329, B:78:0x032d, B:113:0x0442, B:115:0x0469, B:68:0x02ce, B:70:0x02e5, B:72:0x02e9, B:53:0x01d6, B:64:0x027e, B:60:0x0259), top: B:162:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0393 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0394  */
    /* JADX WARN: Code duplicated, block: B:85:0x03a2 A[Catch: all -> 0x0126, TryCatch #0 {all -> 0x0126, blocks: (B:40:0x0111, B:83:0x039d, B:85:0x03a2, B:89:0x03b1, B:92:0x03ca, B:95:0x03d5, B:97:0x03d9), top: B:159:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:88:0x03af  */
    /* JADX WARN: Code duplicated, block: B:91:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:92:0x03ca A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #0 {all -> 0x0126, blocks: (B:40:0x0111, B:83:0x039d, B:85:0x03a2, B:89:0x03b1, B:92:0x03ca, B:95:0x03d5, B:97:0x03d9), top: B:159:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x03d5 A[Catch: all -> 0x0126, TRY_ENTER, TryCatch #0 {all -> 0x0126, blocks: (B:40:0x0111, B:83:0x039d, B:85:0x03a2, B:89:0x03b1, B:92:0x03ca, B:95:0x03d5, B:97:0x03d9), top: B:159:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x03d9 A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #0 {all -> 0x0126, blocks: (B:40:0x0111, B:83:0x039d, B:85:0x03a2, B:89:0x03b1, B:92:0x03ca, B:95:0x03d5, B:97:0x03d9), top: B:159:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x03fd A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00ba: MOVE (r4 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:32:0x00ba */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r6v51 */
    public final Object w(C2378Ww0 c2378Ww0, String str, String str2, String str3, boolean z, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C3237bz0 c3237bz0;
        Object obj;
        boolean z2;
        String str4;
        String str5;
        String str6;
        C5646kz0 c5646kz0;
        C2378Ww0 c2378Ww1;
        String str7;
        C5646kz0 c5646kz1;
        boolean z3;
        AbstractC5506kS1 abstractC5506kS1;
        long jCurrentTimeMillis;
        String string;
        Object objH;
        String str8;
        AbstractC5506kS1 abstractC5506kS2;
        boolean z4;
        C5646kz0 c5646kz2;
        String str9;
        long j;
        C6578oS1 c6578oS1D;
        String str10;
        String str11;
        XU xu;
        String str12;
        C2378Ww0 c2378Ww2;
        C5646kz0 c5646kz3;
        boolean z5;
        String str13;
        Object objH2;
        C6846pS1 c6846pS1;
        long j2;
        boolean z6;
        String str14;
        C5646kz0 c5646kz4;
        String str15;
        String str16;
        C6578oS1 c6578oS1;
        C6982py0 c6982py0;
        C6578oS1 c6578oS2;
        XU xu2;
        C5646kz0 c5646kz5;
        String str17;
        String str18;
        AbstractC5506kS1 abstractC5506kS3;
        String str19;
        String str20;
        C6982py0 c6982py1;
        String str21;
        C6578oS1 c6578oS3;
        String str22;
        C6982py0 c6982py2;
        C6578oS1 c6578oS4;
        C5646kz0 c5646kz6;
        String str23;
        String str24;
        ExecutorC8203uX executorC8203uX;
        C3772dz0 c3772dz0;
        String str25;
        String str26;
        C5646kz0 c5646kz7;
        String str27;
        JSONObject jSONObject;
        String str28;
        C5646kz0 c5646kz8;
        JSONObject jSONObject2;
        JSONObject jSONObjectN;
        String str29;
        ExecutorC8203uX executorC8203uX2;
        C4040ez0 c4040ez0;
        String str30;
        C5646kz0 c5646kz9;
        ExecutorC8203uX executorC8203uX3;
        C4308fz0 c4308fz0;
        int length;
        String string2;
        int i;
        ?? r6;
        if (!(interfaceC4174fU instanceof C3237bz0) || (r6 = (i = (c3237bz0 = (C3237bz0) interfaceC4174fU).f0) & Integer.MIN_VALUE) == 0) {
            c3237bz0 = new C3237bz0(this, interfaceC4174fU);
        } else {
            c3237bz0.f0 = i - Integer.MIN_VALUE;
        }
        C3237bz0 c3237bz1 = c3237bz0;
        Object objH3 = c3237bz1.d0;
        XU xu3 = XU.O;
        Object obj2 = c3237bz1.f0;
        String str31 = "_reason";
        String str32 = "message";
        String str33 = "success";
        try {
            try {
                try {
                    switch (obj2) {
                        case 0:
                            Gg3.i(objH3);
                            String strF = AbstractC9121xx0.f();
                            AbstractC9121xx0.a.add(strF);
                            C7513rx0 c7513rx0 = new C7513rx0(strF, "edit: ".concat(AbstractC5868ln2.p0(1994, str)), "", "edit", 0, 0, System.currentTimeMillis());
                            ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
                            C3505cz0 c3505cz0 = new C3505cz0(this, c7513rx0, null);
                            c3237bz1.R = this;
                            c3237bz1.S = c2378Ww0;
                            c3237bz1.T = str;
                            c3237bz1.U = str2;
                            c3237bz1.V = str3;
                            c3237bz1.W = strF;
                            z2 = z;
                            c3237bz1.b0 = z2;
                            c3237bz1.f0 = 1;
                            if (AbstractC5030if3.h(executorC8203uX4, c3505cz0, c3237bz1) == xu3) {
                                return xu3;
                            }
                            str4 = str2;
                            str5 = str3;
                            str6 = str;
                            c5646kz0 = this;
                            c2378Ww1 = c2378Ww0;
                            str7 = strF;
                            ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
                            C4844hz0 c4844hz0 = new C4844hz0(str6, c2378Ww1, str7, null);
                            c3237bz1.R = c5646kz0;
                            c3237bz1.S = c2378Ww1;
                            c3237bz1.T = str6;
                            c3237bz1.U = str4;
                            c3237bz1.V = str5;
                            c3237bz1.W = str7;
                            c3237bz1.b0 = z2;
                            c3237bz1.f0 = 2;
                            objH3 = AbstractC5030if3.h(executorC8203uX5, c4844hz0, c3237bz1);
                            if (objH3 == xu3) {
                                return xu3;
                            }
                            boolean z7 = z2;
                            c5646kz1 = c5646kz0;
                            z3 = z7;
                            abstractC5506kS1 = (AbstractC5506kS1) objH3;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            ZoneId zoneId = C7114qS1.a;
                            string = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(C7114qS1.a).toLocalDate().toString();
                            ExecutorC8203uX executorC8203uX6 = AbstractC5651l00.b;
                            C5378jz0 c5378jz0 = new C5378jz0(c5646kz1, null);
                            c3237bz1.R = c5646kz1;
                            c3237bz1.S = c2378Ww1;
                            c3237bz1.T = str6;
                            c3237bz1.U = str4;
                            c3237bz1.V = str5;
                            c3237bz1.W = str7;
                            c3237bz1.X = abstractC5506kS1;
                            c3237bz1.Y = string;
                            c3237bz1.b0 = z3;
                            c3237bz1.c0 = jCurrentTimeMillis;
                            c3237bz1.f0 = 3;
                            objH = AbstractC5030if3.h(executorC8203uX6, c5378jz0, c3237bz1);
                            if (objH == xu3) {
                                return xu3;
                            }
                            str8 = string;
                            abstractC5506kS2 = abstractC5506kS1;
                            objH3 = objH;
                            z4 = z3;
                            c5646kz2 = c5646kz1;
                            str9 = str4;
                            j = jCurrentTimeMillis;
                            C6846pS1 c6846pS2 = (C6846pS1) objH3;
                            c6578oS1D = C7114qS1.d(abstractC5506kS2, c6846pS2, j, true, 8);
                            if (c6578oS1D.a == 1 || !(abstractC5506kS2 instanceof C4168fS1)) {
                                str31 = str31;
                                str10 = str32;
                                str11 = str33;
                                xu = xu3;
                                str12 = str8;
                                c2378Ww2 = c2378Ww1;
                                String str34 = str6;
                                c5646kz3 = c5646kz2;
                                z5 = z4;
                                str13 = str34;
                            } else {
                                AX ax = AbstractC5651l00.a;
                                long j3 = j;
                                C4576gz0 c4576gz0 = new C4576gz0(c5646kz2, (C4168fS1) abstractC5506kS2, null);
                                c3237bz1.R = c5646kz2;
                                c3237bz1.S = c2378Ww1;
                                c3237bz1.T = str6;
                                c3237bz1.U = str9;
                                c3237bz1.V = str5;
                                c3237bz1.W = str7;
                                c3237bz1.X = abstractC5506kS2;
                                c3237bz1.Y = str8;
                                c3237bz1.Z = c6846pS2;
                                c3237bz1.a0 = c6578oS1D;
                                c3237bz1.b0 = z4;
                                c3237bz1.c0 = j3;
                                c3237bz1.f0 = 4;
                                objH2 = AbstractC5030if3.h(ax, c4576gz0, c3237bz1);
                                xu = xu3;
                                if (objH2 == xu) {
                                    return xu;
                                }
                                c6846pS1 = c6846pS2;
                                j2 = j3;
                                z6 = z4;
                                str14 = str5;
                                str12 = str8;
                                c5646kz4 = c5646kz2;
                                str15 = str6;
                                c6982py0 = (C6982py0) objH2;
                                if (c6982py0 == null) {
                                    String strP0 = AbstractC5868ln2.p0(200, str15);
                                    C2296Wb2 c2296Wb2 = c6982py0.b;
                                    XU xu4 = xu;
                                    c6578oS2 = c6578oS1D;
                                    C7246qx0 c7246qx0 = new C7246qx0(strP0, c2296Wb2.b, c2296Wb2.c, c2296Wb2.d, "edit", ((C4168fS1) abstractC5506kS2).d, str7, ((C4168fS1) abstractC5506kS2).e);
                                    ExecutorC8203uX executorC8203uX7 = AbstractC5651l00.b;
                                    C5110iz0 c5110iz0 = new C5110iz0(c5646kz4, str15, c6982py0, c7246qx0, null);
                                    c3237bz1.R = c5646kz4;
                                    c3237bz1.S = str15;
                                    c3237bz1.T = str9;
                                    c3237bz1.U = str14;
                                    c3237bz1.V = str7;
                                    c3237bz1.W = abstractC5506kS2;
                                    c3237bz1.X = str12;
                                    c3237bz1.Y = c6578oS2;
                                    c3237bz1.Z = c6982py0;
                                    c3237bz1.a0 = null;
                                    c3237bz1.f0 = 5;
                                    objH3 = AbstractC5030if3.h(executorC8203uX7, c5110iz0, c3237bz1);
                                    xu2 = xu4;
                                    if (objH3 == xu2) {
                                        return xu2;
                                    }
                                    c5646kz5 = c5646kz4;
                                    str17 = str7;
                                    str18 = str14;
                                    abstractC5506kS3 = abstractC5506kS2;
                                    str19 = str9;
                                    str20 = str15;
                                    c6982py1 = c6982py0;
                                    str21 = str12;
                                    c6578oS3 = c6578oS2;
                                    str22 = (String) objH3;
                                    if (str22 == null) {
                                        if (((C4168fS1) abstractC5506kS3).d.length() > 0) {
                                            str27 = "Image ban gayi thi par abhi gallery me save nahi hui. Wo 7 din tak menu ke 'Meri photos' me rahegi - wahan se download ho jayegi, aur agli baar main khud bhi save karne ki koshish karungi.";
                                        } else {
                                            str27 = "Edit ban gaya tha par gallery me save nahi hua — isliye abhi koi edited photo NAHI hai.";
                                        }
                                        jSONObject = new JSONObject();
                                        jSONObject.put(str33, false);
                                        jSONObject.put(str32, str27);
                                        if (!AbstractC8011tn2.o("error")) {
                                            jSONObject.put(str31, "error");
                                        }
                                        AbstractC9121xx0.a.remove(str17);
                                        return jSONObject;
                                    }
                                    if (c6578oS3.c) {
                                        executorC8203uX = AbstractC5651l00.b;
                                        c3772dz0 = new C3772dz0(c5646kz5, str21, null);
                                        c3237bz1.R = c5646kz5;
                                        c3237bz1.S = str20;
                                        c3237bz1.T = str19;
                                        c3237bz1.U = str18;
                                        c3237bz1.V = str17;
                                        c3237bz1.W = c6578oS3;
                                        c3237bz1.X = c6982py1;
                                        c3237bz1.Y = str22;
                                        c3237bz1.Z = null;
                                        c3237bz1.f0 = 6;
                                        if (AbstractC5030if3.h(executorC8203uX, c3772dz0, c3237bz1) == xu2) {
                                            return xu2;
                                        }
                                        str25 = str22;
                                        str26 = str17;
                                        c5646kz7 = c5646kz5;
                                        c6578oS4 = c6578oS3;
                                        str24 = str26;
                                        str23 = str25;
                                        c6982py2 = c6982py1;
                                        c5646kz6 = c5646kz7;
                                    } else {
                                        c6982py2 = c6982py1;
                                        c6578oS4 = c6578oS3;
                                        c5646kz6 = c5646kz5;
                                        str23 = str22;
                                        str24 = str17;
                                    }
                                    String str35 = str18;
                                    try {
                                        C2296Wb2 c2296Wb3 = c6982py2.b;
                                        String str36 = c6578oS4.b;
                                        c3237bz1.R = str24;
                                        c3237bz1.S = null;
                                        c3237bz1.T = null;
                                        c3237bz1.U = null;
                                        c3237bz1.V = null;
                                        c3237bz1.W = null;
                                        c3237bz1.X = null;
                                        c3237bz1.Y = null;
                                        c3237bz1.Z = null;
                                        c3237bz1.f0 = 7;
                                        objH3 = c5646kz6.f(str23, c2296Wb3, "meri apni photo service", str19, str20, str35, str36, c3237bz1);
                                        if (objH3 == xu2) {
                                            return xu2;
                                        }
                                        str28 = str24;
                                        AbstractC9121xx0.a.remove(str28);
                                        return objH3;
                                    } catch (Throwable th) {
                                        th = th;
                                        obj2 = str24;
                                        AbstractC9121xx0.a.remove(obj2);
                                        throw th;
                                    }
                                }
                                str31 = str31;
                                str10 = str32;
                                str11 = str33;
                                c5646kz3 = c5646kz4;
                                c6578oS1D = C7114qS1.d(new C2830aS1("not a picture"), c6846pS1, j2, true, 8);
                                c2378Ww2 = c2378Ww1;
                                str13 = str15;
                                z5 = z6;
                            }
                            c3237bz1.R = c5646kz3;
                            c3237bz1.S = c2378Ww2;
                            c3237bz1.T = str13;
                            c3237bz1.U = str7;
                            c3237bz1.V = str12;
                            c3237bz1.W = c6578oS1D;
                            c3237bz1.X = null;
                            c3237bz1.Y = null;
                            c3237bz1.Z = null;
                            c3237bz1.a0 = null;
                            c3237bz1.b0 = z5;
                            c3237bz1.f0 = 8;
                            if (c5646kz3.t(str7, abstractC5506kS2, c3237bz1) == xu) {
                                return xu;
                            }
                            C6578oS1 c6578oS5 = c6578oS1D;
                            str16 = str7;
                            c6578oS1 = c6578oS5;
                            if (c6578oS1.a == 3) {
                                String str37 = c6578oS1.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put(str11, false);
                                jSONObject2.put(str10, str37);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    jSONObject2.put(str31, "blocked_by_policy");
                                }
                                AbstractC9121xx0.a.remove(str16);
                                return jSONObject2;
                            }
                            c3237bz1.R = c5646kz3;
                            c3237bz1.S = str16;
                            c3237bz1.T = str12;
                            c3237bz1.U = c6578oS1;
                            c3237bz1.V = null;
                            c3237bz1.W = null;
                            c3237bz1.f0 = 9;
                            objH3 = c5646kz3.k(c2378Ww2, str13, z5, c3237bz1);
                            if (objH3 == xu) {
                                return xu;
                            }
                            c5646kz8 = c5646kz3;
                            jSONObjectN = (JSONObject) objH3;
                            if (c6578oS1.d) {
                                executorC8203uX2 = AbstractC5651l00.b;
                                c4040ez0 = new C4040ez0(c5646kz8, str12, null);
                                c3237bz1.R = c5646kz8;
                                c3237bz1.S = str16;
                                c3237bz1.T = str12;
                                c3237bz1.U = c6578oS1;
                                c3237bz1.V = jSONObjectN;
                                c3237bz1.f0 = 10;
                                if (AbstractC5030if3.h(executorC8203uX2, c4040ez0, c3237bz1) == xu) {
                                    return xu;
                                }
                                str30 = str16;
                                str29 = str12;
                                str16 = str30;
                            } else {
                                str29 = str12;
                            }
                            c5646kz9 = c5646kz8;
                            if (c6578oS1.e) {
                                executorC8203uX3 = AbstractC5651l00.b;
                                c4308fz0 = new C4308fz0(c5646kz9, str29, null);
                                c3237bz1.R = c5646kz9;
                                c3237bz1.S = str16;
                                c3237bz1.T = c6578oS1;
                                c3237bz1.U = jSONObjectN;
                                c3237bz1.V = null;
                                c3237bz1.f0 = 11;
                                if (AbstractC5030if3.h(executorC8203uX3, c4308fz0, c3237bz1) == xu) {
                                    return xu;
                                }
                            }
                            length = c6578oS1.f.length();
                            string2 = c6578oS1.b;
                            if (length > 0 && jSONObjectN.optBoolean(str11)) {
                                string2 = AbstractC5868ln2.s0(string2 + " " + c6578oS1.f).toString();
                            }
                            if (string2.length() != 0) {
                                c5646kz9.getClass();
                                jSONObjectN = n(string2, jSONObjectN);
                            }
                            AbstractC9121xx0.a.remove(str16);
                            return jSONObjectN;
                        case 1:
                            boolean z8 = c3237bz1.b0;
                            str7 = (String) c3237bz1.W;
                            str5 = (String) c3237bz1.V;
                            str4 = (String) c3237bz1.U;
                            str6 = (String) c3237bz1.T;
                            c2378Ww1 = (C2378Ww0) c3237bz1.S;
                            C5646kz0 c5646kz10 = (C5646kz0) c3237bz1.R;
                            Gg3.i(objH3);
                            z2 = z8;
                            c5646kz0 = c5646kz10;
                            ExecutorC8203uX executorC8203uX8 = AbstractC5651l00.b;
                            C4844hz0 c4844hz1 = new C4844hz0(str6, c2378Ww1, str7, null);
                            c3237bz1.R = c5646kz0;
                            c3237bz1.S = c2378Ww1;
                            c3237bz1.T = str6;
                            c3237bz1.U = str4;
                            c3237bz1.V = str5;
                            c3237bz1.W = str7;
                            c3237bz1.b0 = z2;
                            c3237bz1.f0 = 2;
                            objH3 = AbstractC5030if3.h(executorC8203uX8, c4844hz1, c3237bz1);
                            if (objH3 == xu3) {
                                return xu3;
                            }
                            boolean z9 = z2;
                            c5646kz1 = c5646kz0;
                            z3 = z9;
                            abstractC5506kS1 = (AbstractC5506kS1) objH3;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            ZoneId zoneId2 = C7114qS1.a;
                            string = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(C7114qS1.a).toLocalDate().toString();
                            ExecutorC8203uX executorC8203uX9 = AbstractC5651l00.b;
                            C5378jz0 c5378jz1 = new C5378jz0(c5646kz1, null);
                            c3237bz1.R = c5646kz1;
                            c3237bz1.S = c2378Ww1;
                            c3237bz1.T = str6;
                            c3237bz1.U = str4;
                            c3237bz1.V = str5;
                            c3237bz1.W = str7;
                            c3237bz1.X = abstractC5506kS1;
                            c3237bz1.Y = string;
                            c3237bz1.b0 = z3;
                            c3237bz1.c0 = jCurrentTimeMillis;
                            c3237bz1.f0 = 3;
                            objH = AbstractC5030if3.h(executorC8203uX9, c5378jz1, c3237bz1);
                            if (objH == xu3) {
                                return xu3;
                            }
                            str8 = string;
                            abstractC5506kS2 = abstractC5506kS1;
                            objH3 = objH;
                            z4 = z3;
                            c5646kz2 = c5646kz1;
                            str9 = str4;
                            j = jCurrentTimeMillis;
                            C6846pS1 c6846pS3 = (C6846pS1) objH3;
                            c6578oS1D = C7114qS1.d(abstractC5506kS2, c6846pS3, j, true, 8);
                            if (c6578oS1D.a == 1) {
                                break;
                            }
                            str31 = str31;
                            str10 = str32;
                            str11 = str33;
                            xu = xu3;
                            str12 = str8;
                            c2378Ww2 = c2378Ww1;
                            String str38 = str6;
                            c5646kz3 = c5646kz2;
                            z5 = z4;
                            str13 = str38;
                            c3237bz1.R = c5646kz3;
                            c3237bz1.S = c2378Ww2;
                            c3237bz1.T = str13;
                            c3237bz1.U = str7;
                            c3237bz1.V = str12;
                            c3237bz1.W = c6578oS1D;
                            c3237bz1.X = null;
                            c3237bz1.Y = null;
                            c3237bz1.Z = null;
                            c3237bz1.a0 = null;
                            c3237bz1.b0 = z5;
                            c3237bz1.f0 = 8;
                            if (c5646kz3.t(str7, abstractC5506kS2, c3237bz1) == xu) {
                                return xu;
                            }
                            C6578oS1 c6578oS6 = c6578oS1D;
                            str16 = str7;
                            c6578oS1 = c6578oS6;
                            if (c6578oS1.a == 3) {
                                String str39 = c6578oS1.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put(str11, false);
                                jSONObject2.put(str10, str39);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    jSONObject2.put(str31, "blocked_by_policy");
                                }
                                AbstractC9121xx0.a.remove(str16);
                                return jSONObject2;
                            }
                            c3237bz1.R = c5646kz3;
                            c3237bz1.S = str16;
                            c3237bz1.T = str12;
                            c3237bz1.U = c6578oS1;
                            c3237bz1.V = null;
                            c3237bz1.W = null;
                            c3237bz1.f0 = 9;
                            objH3 = c5646kz3.k(c2378Ww2, str13, z5, c3237bz1);
                            if (objH3 == xu) {
                                return xu;
                            }
                            c5646kz8 = c5646kz3;
                            jSONObjectN = (JSONObject) objH3;
                            if (c6578oS1.d) {
                                executorC8203uX2 = AbstractC5651l00.b;
                                c4040ez0 = new C4040ez0(c5646kz8, str12, null);
                                c3237bz1.R = c5646kz8;
                                c3237bz1.S = str16;
                                c3237bz1.T = str12;
                                c3237bz1.U = c6578oS1;
                                c3237bz1.V = jSONObjectN;
                                c3237bz1.f0 = 10;
                                if (AbstractC5030if3.h(executorC8203uX2, c4040ez0, c3237bz1) == xu) {
                                    return xu;
                                }
                                str30 = str16;
                                str29 = str12;
                                str16 = str30;
                            } else {
                                str29 = str12;
                            }
                            c5646kz9 = c5646kz8;
                            if (c6578oS1.e) {
                                executorC8203uX3 = AbstractC5651l00.b;
                                c4308fz0 = new C4308fz0(c5646kz9, str29, null);
                                c3237bz1.R = c5646kz9;
                                c3237bz1.S = str16;
                                c3237bz1.T = c6578oS1;
                                c3237bz1.U = jSONObjectN;
                                c3237bz1.V = null;
                                c3237bz1.f0 = 11;
                                if (AbstractC5030if3.h(executorC8203uX3, c4308fz0, c3237bz1) == xu) {
                                    return xu;
                                }
                            }
                            length = c6578oS1.f.length();
                            string2 = c6578oS1.b;
                            if (length > 0) {
                                string2 = AbstractC5868ln2.s0(string2 + " " + c6578oS1.f).toString();
                            }
                            if (string2.length() != 0) {
                                c5646kz9.getClass();
                                jSONObjectN = n(string2, jSONObjectN);
                            }
                            AbstractC9121xx0.a.remove(str16);
                            return jSONObjectN;
                        case 2:
                            z3 = c3237bz1.b0;
                            str7 = (String) c3237bz1.W;
                            str5 = (String) c3237bz1.V;
                            str4 = (String) c3237bz1.U;
                            str6 = (String) c3237bz1.T;
                            c2378Ww1 = (C2378Ww0) c3237bz1.S;
                            c5646kz1 = (C5646kz0) c3237bz1.R;
                            Gg3.i(objH3);
                            abstractC5506kS1 = (AbstractC5506kS1) objH3;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            ZoneId zoneId3 = C7114qS1.a;
                            string = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(C7114qS1.a).toLocalDate().toString();
                            ExecutorC8203uX executorC8203uX10 = AbstractC5651l00.b;
                            C5378jz0 c5378jz2 = new C5378jz0(c5646kz1, null);
                            c3237bz1.R = c5646kz1;
                            c3237bz1.S = c2378Ww1;
                            c3237bz1.T = str6;
                            c3237bz1.U = str4;
                            c3237bz1.V = str5;
                            c3237bz1.W = str7;
                            c3237bz1.X = abstractC5506kS1;
                            c3237bz1.Y = string;
                            c3237bz1.b0 = z3;
                            c3237bz1.c0 = jCurrentTimeMillis;
                            c3237bz1.f0 = 3;
                            objH = AbstractC5030if3.h(executorC8203uX10, c5378jz2, c3237bz1);
                            if (objH == xu3) {
                                return xu3;
                            }
                            str8 = string;
                            abstractC5506kS2 = abstractC5506kS1;
                            objH3 = objH;
                            z4 = z3;
                            c5646kz2 = c5646kz1;
                            str9 = str4;
                            j = jCurrentTimeMillis;
                            C6846pS1 c6846pS4 = (C6846pS1) objH3;
                            c6578oS1D = C7114qS1.d(abstractC5506kS2, c6846pS4, j, true, 8);
                            if (c6578oS1D.a == 1) {
                                break;
                            }
                            str31 = str31;
                            str10 = str32;
                            str11 = str33;
                            xu = xu3;
                            str12 = str8;
                            c2378Ww2 = c2378Ww1;
                            String str310 = str6;
                            c5646kz3 = c5646kz2;
                            z5 = z4;
                            str13 = str310;
                            c3237bz1.R = c5646kz3;
                            c3237bz1.S = c2378Ww2;
                            c3237bz1.T = str13;
                            c3237bz1.U = str7;
                            c3237bz1.V = str12;
                            c3237bz1.W = c6578oS1D;
                            c3237bz1.X = null;
                            c3237bz1.Y = null;
                            c3237bz1.Z = null;
                            c3237bz1.a0 = null;
                            c3237bz1.b0 = z5;
                            c3237bz1.f0 = 8;
                            if (c5646kz3.t(str7, abstractC5506kS2, c3237bz1) == xu) {
                                return xu;
                            }
                            C6578oS1 c6578oS7 = c6578oS1D;
                            str16 = str7;
                            c6578oS1 = c6578oS7;
                            if (c6578oS1.a == 3) {
                                String str311 = c6578oS1.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put(str11, false);
                                jSONObject2.put(str10, str311);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    jSONObject2.put(str31, "blocked_by_policy");
                                }
                                AbstractC9121xx0.a.remove(str16);
                                return jSONObject2;
                            }
                            c3237bz1.R = c5646kz3;
                            c3237bz1.S = str16;
                            c3237bz1.T = str12;
                            c3237bz1.U = c6578oS1;
                            c3237bz1.V = null;
                            c3237bz1.W = null;
                            c3237bz1.f0 = 9;
                            objH3 = c5646kz3.k(c2378Ww2, str13, z5, c3237bz1);
                            if (objH3 == xu) {
                                return xu;
                            }
                            c5646kz8 = c5646kz3;
                            jSONObjectN = (JSONObject) objH3;
                            if (c6578oS1.d) {
                                executorC8203uX2 = AbstractC5651l00.b;
                                c4040ez0 = new C4040ez0(c5646kz8, str12, null);
                                c3237bz1.R = c5646kz8;
                                c3237bz1.S = str16;
                                c3237bz1.T = str12;
                                c3237bz1.U = c6578oS1;
                                c3237bz1.V = jSONObjectN;
                                c3237bz1.f0 = 10;
                                if (AbstractC5030if3.h(executorC8203uX2, c4040ez0, c3237bz1) == xu) {
                                    return xu;
                                }
                                str30 = str16;
                                str29 = str12;
                                str16 = str30;
                            } else {
                                str29 = str12;
                            }
                            c5646kz9 = c5646kz8;
                            if (c6578oS1.e) {
                                executorC8203uX3 = AbstractC5651l00.b;
                                c4308fz0 = new C4308fz0(c5646kz9, str29, null);
                                c3237bz1.R = c5646kz9;
                                c3237bz1.S = str16;
                                c3237bz1.T = c6578oS1;
                                c3237bz1.U = jSONObjectN;
                                c3237bz1.V = null;
                                c3237bz1.f0 = 11;
                                if (AbstractC5030if3.h(executorC8203uX3, c4308fz0, c3237bz1) == xu) {
                                    return xu;
                                }
                            }
                            length = c6578oS1.f.length();
                            string2 = c6578oS1.b;
                            if (length > 0) {
                                string2 = AbstractC5868ln2.s0(string2 + " " + c6578oS1.f).toString();
                            }
                            if (string2.length() != 0) {
                                c5646kz9.getClass();
                                jSONObjectN = n(string2, jSONObjectN);
                            }
                            AbstractC9121xx0.a.remove(str16);
                            return jSONObjectN;
                        case 3:
                            long j4 = c3237bz1.c0;
                            boolean z10 = c3237bz1.b0;
                            String str40 = (String) c3237bz1.Y;
                            AbstractC5506kS1 abstractC5506kS4 = (AbstractC5506kS1) c3237bz1.X;
                            String str41 = (String) c3237bz1.W;
                            String str42 = (String) c3237bz1.V;
                            str9 = (String) c3237bz1.U;
                            String str43 = (String) c3237bz1.T;
                            C2378Ww0 c2378Ww3 = (C2378Ww0) c3237bz1.S;
                            c5646kz2 = (C5646kz0) c3237bz1.R;
                            Gg3.i(objH3);
                            z4 = z10;
                            str8 = str40;
                            abstractC5506kS2 = abstractC5506kS4;
                            c2378Ww1 = c2378Ww3;
                            str6 = str43;
                            j = j4;
                            str7 = str41;
                            str5 = str42;
                            C6846pS1 c6846pS5 = (C6846pS1) objH3;
                            c6578oS1D = C7114qS1.d(abstractC5506kS2, c6846pS5, j, true, 8);
                            if (c6578oS1D.a == 1) {
                                break;
                            }
                            str31 = str31;
                            str10 = str32;
                            str11 = str33;
                            xu = xu3;
                            str12 = str8;
                            c2378Ww2 = c2378Ww1;
                            String str312 = str6;
                            c5646kz3 = c5646kz2;
                            z5 = z4;
                            str13 = str312;
                            c3237bz1.R = c5646kz3;
                            c3237bz1.S = c2378Ww2;
                            c3237bz1.T = str13;
                            c3237bz1.U = str7;
                            c3237bz1.V = str12;
                            c3237bz1.W = c6578oS1D;
                            c3237bz1.X = null;
                            c3237bz1.Y = null;
                            c3237bz1.Z = null;
                            c3237bz1.a0 = null;
                            c3237bz1.b0 = z5;
                            c3237bz1.f0 = 8;
                            if (c5646kz3.t(str7, abstractC5506kS2, c3237bz1) == xu) {
                                return xu;
                            }
                            C6578oS1 c6578oS8 = c6578oS1D;
                            str16 = str7;
                            c6578oS1 = c6578oS8;
                            if (c6578oS1.a == 3) {
                                String str313 = c6578oS1.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put(str11, false);
                                jSONObject2.put(str10, str313);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    jSONObject2.put(str31, "blocked_by_policy");
                                }
                                AbstractC9121xx0.a.remove(str16);
                                return jSONObject2;
                            }
                            c3237bz1.R = c5646kz3;
                            c3237bz1.S = str16;
                            c3237bz1.T = str12;
                            c3237bz1.U = c6578oS1;
                            c3237bz1.V = null;
                            c3237bz1.W = null;
                            c3237bz1.f0 = 9;
                            objH3 = c5646kz3.k(c2378Ww2, str13, z5, c3237bz1);
                            if (objH3 == xu) {
                                return xu;
                            }
                            c5646kz8 = c5646kz3;
                            jSONObjectN = (JSONObject) objH3;
                            if (c6578oS1.d) {
                                executorC8203uX2 = AbstractC5651l00.b;
                                c4040ez0 = new C4040ez0(c5646kz8, str12, null);
                                c3237bz1.R = c5646kz8;
                                c3237bz1.S = str16;
                                c3237bz1.T = str12;
                                c3237bz1.U = c6578oS1;
                                c3237bz1.V = jSONObjectN;
                                c3237bz1.f0 = 10;
                                if (AbstractC5030if3.h(executorC8203uX2, c4040ez0, c3237bz1) == xu) {
                                    return xu;
                                }
                                str30 = str16;
                                str29 = str12;
                                str16 = str30;
                            } else {
                                str29 = str12;
                            }
                            c5646kz9 = c5646kz8;
                            if (c6578oS1.e) {
                                executorC8203uX3 = AbstractC5651l00.b;
                                c4308fz0 = new C4308fz0(c5646kz9, str29, null);
                                c3237bz1.R = c5646kz9;
                                c3237bz1.S = str16;
                                c3237bz1.T = c6578oS1;
                                c3237bz1.U = jSONObjectN;
                                c3237bz1.V = null;
                                c3237bz1.f0 = 11;
                                if (AbstractC5030if3.h(executorC8203uX3, c4308fz0, c3237bz1) == xu) {
                                    return xu;
                                }
                            }
                            length = c6578oS1.f.length();
                            string2 = c6578oS1.b;
                            if (length > 0) {
                                string2 = AbstractC5868ln2.s0(string2 + " " + c6578oS1.f).toString();
                            }
                            if (string2.length() != 0) {
                                c5646kz9.getClass();
                                jSONObjectN = n(string2, jSONObjectN);
                            }
                            AbstractC9121xx0.a.remove(str16);
                            return jSONObjectN;
                        case 4:
                            long j5 = c3237bz1.c0;
                            boolean z11 = c3237bz1.b0;
                            C6578oS1 c6578oS9 = c3237bz1.a0;
                            C6846pS1 c6846pS6 = (C6846pS1) c3237bz1.Z;
                            String str44 = (String) c3237bz1.Y;
                            AbstractC5506kS1 abstractC5506kS5 = (AbstractC5506kS1) c3237bz1.X;
                            String str45 = (String) c3237bz1.W;
                            String str46 = (String) c3237bz1.V;
                            String str47 = (String) c3237bz1.U;
                            String str48 = (String) c3237bz1.T;
                            C2378Ww0 c2378Ww4 = (C2378Ww0) c3237bz1.S;
                            C5646kz0 c5646kz11 = (C5646kz0) c3237bz1.R;
                            try {
                                Gg3.i(objH3);
                                c5646kz4 = c5646kz11;
                                c6846pS1 = c6846pS6;
                                str31 = "_reason";
                                str32 = "message";
                                str33 = "success";
                                j2 = j5;
                                abstractC5506kS2 = abstractC5506kS5;
                                str15 = str48;
                                c2378Ww1 = c2378Ww4;
                                xu = xu3;
                                str14 = str46;
                                str12 = str44;
                                objH2 = objH3;
                                c6578oS1D = c6578oS9;
                                str7 = str45;
                                z6 = z11;
                                str9 = str47;
                                c6982py0 = (C6982py0) objH2;
                                if (c6982py0 == null) {
                                    str31 = str31;
                                    str10 = str32;
                                    str11 = str33;
                                    c5646kz3 = c5646kz4;
                                    c6578oS1D = C7114qS1.d(new C2830aS1("not a picture"), c6846pS1, j2, true, 8);
                                    c2378Ww2 = c2378Ww1;
                                    str13 = str15;
                                    z5 = z6;
                                    c3237bz1.R = c5646kz3;
                                    c3237bz1.S = c2378Ww2;
                                    c3237bz1.T = str13;
                                    c3237bz1.U = str7;
                                    c3237bz1.V = str12;
                                    c3237bz1.W = c6578oS1D;
                                    c3237bz1.X = null;
                                    c3237bz1.Y = null;
                                    c3237bz1.Z = null;
                                    c3237bz1.a0 = null;
                                    c3237bz1.b0 = z5;
                                    c3237bz1.f0 = 8;
                                    if (c5646kz3.t(str7, abstractC5506kS2, c3237bz1) == xu) {
                                        return xu;
                                    }
                                    C6578oS1 c6578oS10 = c6578oS1D;
                                    str16 = str7;
                                    c6578oS1 = c6578oS10;
                                    if (c6578oS1.a == 3) {
                                        String str314 = c6578oS1.b;
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put(str11, false);
                                        jSONObject2.put(str10, str314);
                                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                                            jSONObject2.put(str31, "blocked_by_policy");
                                        }
                                        AbstractC9121xx0.a.remove(str16);
                                        return jSONObject2;
                                    }
                                    c3237bz1.R = c5646kz3;
                                    c3237bz1.S = str16;
                                    c3237bz1.T = str12;
                                    c3237bz1.U = c6578oS1;
                                    c3237bz1.V = null;
                                    c3237bz1.W = null;
                                    c3237bz1.f0 = 9;
                                    objH3 = c5646kz3.k(c2378Ww2, str13, z5, c3237bz1);
                                    if (objH3 == xu) {
                                        return xu;
                                    }
                                    c5646kz8 = c5646kz3;
                                    jSONObjectN = (JSONObject) objH3;
                                    if (c6578oS1.d) {
                                        executorC8203uX2 = AbstractC5651l00.b;
                                        c4040ez0 = new C4040ez0(c5646kz8, str12, null);
                                        c3237bz1.R = c5646kz8;
                                        c3237bz1.S = str16;
                                        c3237bz1.T = str12;
                                        c3237bz1.U = c6578oS1;
                                        c3237bz1.V = jSONObjectN;
                                        c3237bz1.f0 = 10;
                                        if (AbstractC5030if3.h(executorC8203uX2, c4040ez0, c3237bz1) == xu) {
                                            return xu;
                                        }
                                        str30 = str16;
                                        str29 = str12;
                                        str16 = str30;
                                    } else {
                                        str29 = str12;
                                    }
                                    c5646kz9 = c5646kz8;
                                    if (c6578oS1.e) {
                                        executorC8203uX3 = AbstractC5651l00.b;
                                        c4308fz0 = new C4308fz0(c5646kz9, str29, null);
                                        c3237bz1.R = c5646kz9;
                                        c3237bz1.S = str16;
                                        c3237bz1.T = c6578oS1;
                                        c3237bz1.U = jSONObjectN;
                                        c3237bz1.V = null;
                                        c3237bz1.f0 = 11;
                                        if (AbstractC5030if3.h(executorC8203uX3, c4308fz0, c3237bz1) == xu) {
                                            return xu;
                                        }
                                    }
                                    length = c6578oS1.f.length();
                                    string2 = c6578oS1.b;
                                    if (length > 0) {
                                        string2 = AbstractC5868ln2.s0(string2 + " " + c6578oS1.f).toString();
                                    }
                                    if (string2.length() != 0) {
                                        c5646kz9.getClass();
                                        jSONObjectN = n(string2, jSONObjectN);
                                    }
                                    AbstractC9121xx0.a.remove(str16);
                                    return jSONObjectN;
                                }
                                String strP1 = AbstractC5868ln2.p0(200, str15);
                                C2296Wb2 c2296Wb4 = c6982py0.b;
                                XU xu5 = xu;
                                c6578oS2 = c6578oS1D;
                                C7246qx0 c7246qx1 = new C7246qx0(strP1, c2296Wb4.b, c2296Wb4.c, c2296Wb4.d, "edit", ((C4168fS1) abstractC5506kS2).d, str7, ((C4168fS1) abstractC5506kS2).e);
                                ExecutorC8203uX executorC8203uX11 = AbstractC5651l00.b;
                                C5110iz0 c5110iz1 = new C5110iz0(c5646kz4, str15, c6982py0, c7246qx1, null);
                                c3237bz1.R = c5646kz4;
                                c3237bz1.S = str15;
                                c3237bz1.T = str9;
                                c3237bz1.U = str14;
                                c3237bz1.V = str7;
                                c3237bz1.W = abstractC5506kS2;
                                c3237bz1.X = str12;
                                c3237bz1.Y = c6578oS2;
                                c3237bz1.Z = c6982py0;
                                c3237bz1.a0 = null;
                                c3237bz1.f0 = 5;
                                objH3 = AbstractC5030if3.h(executorC8203uX11, c5110iz1, c3237bz1);
                                xu2 = xu5;
                                if (objH3 == xu2) {
                                    return xu2;
                                }
                                c5646kz5 = c5646kz4;
                                str17 = str7;
                                str18 = str14;
                                abstractC5506kS3 = abstractC5506kS2;
                                str19 = str9;
                                str20 = str15;
                                c6982py1 = c6982py0;
                                str21 = str12;
                                c6578oS3 = c6578oS2;
                                str22 = (String) objH3;
                                if (str22 == null) {
                                    if (((C4168fS1) abstractC5506kS3).d.length() > 0) {
                                        str27 = "Image ban gayi thi par abhi gallery me save nahi hui. Wo 7 din tak menu ke 'Meri photos' me rahegi - wahan se download ho jayegi, aur agli baar main khud bhi save karne ki koshish karungi.";
                                    } else {
                                        str27 = "Edit ban gaya tha par gallery me save nahi hua — isliye abhi koi edited photo NAHI hai.";
                                    }
                                    jSONObject = new JSONObject();
                                    jSONObject.put(str33, false);
                                    jSONObject.put(str32, str27);
                                    if (!AbstractC8011tn2.o("error")) {
                                        jSONObject.put(str31, "error");
                                    }
                                    AbstractC9121xx0.a.remove(str17);
                                    return jSONObject;
                                }
                                if (c6578oS3.c) {
                                    executorC8203uX = AbstractC5651l00.b;
                                    c3772dz0 = new C3772dz0(c5646kz5, str21, null);
                                    c3237bz1.R = c5646kz5;
                                    c3237bz1.S = str20;
                                    c3237bz1.T = str19;
                                    c3237bz1.U = str18;
                                    c3237bz1.V = str17;
                                    c3237bz1.W = c6578oS3;
                                    c3237bz1.X = c6982py1;
                                    c3237bz1.Y = str22;
                                    c3237bz1.Z = null;
                                    c3237bz1.f0 = 6;
                                    if (AbstractC5030if3.h(executorC8203uX, c3772dz0, c3237bz1) == xu2) {
                                        return xu2;
                                    }
                                    str25 = str22;
                                    str26 = str17;
                                    c5646kz7 = c5646kz5;
                                    c6578oS4 = c6578oS3;
                                    str24 = str26;
                                    str23 = str25;
                                    c6982py2 = c6982py1;
                                    c5646kz6 = c5646kz7;
                                } else {
                                    c6982py2 = c6982py1;
                                    c6578oS4 = c6578oS3;
                                    c5646kz6 = c5646kz5;
                                    str23 = str22;
                                    str24 = str17;
                                }
                                String str315 = str18;
                                C2296Wb2 c2296Wb5 = c6982py2.b;
                                String str316 = c6578oS4.b;
                                c3237bz1.R = str24;
                                c3237bz1.S = null;
                                c3237bz1.T = null;
                                c3237bz1.U = null;
                                c3237bz1.V = null;
                                c3237bz1.W = null;
                                c3237bz1.X = null;
                                c3237bz1.Y = null;
                                c3237bz1.Z = null;
                                c3237bz1.f0 = 7;
                                objH3 = c5646kz6.f(str23, c2296Wb5, "meri apni photo service", str19, str20, str315, str316, c3237bz1);
                                if (objH3 == xu2) {
                                    return xu2;
                                }
                                str28 = str24;
                                AbstractC9121xx0.a.remove(str28);
                                return objH3;
                            } catch (Throwable th2) {
                                th = th2;
                                obj2 = str45;
                                AbstractC9121xx0.a.remove(obj2);
                                throw th;
                            }
                        case 5:
                            C6982py0 c6982py3 = (C6982py0) c3237bz1.Z;
                            C6578oS1 c6578oS11 = (C6578oS1) c3237bz1.Y;
                            String str49 = (String) c3237bz1.X;
                            abstractC5506kS3 = (AbstractC5506kS1) c3237bz1.W;
                            str17 = (String) c3237bz1.V;
                            String str50 = (String) c3237bz1.U;
                            String str51 = (String) c3237bz1.T;
                            String str52 = (String) c3237bz1.S;
                            c5646kz5 = (C5646kz0) c3237bz1.R;
                            try {
                                Gg3.i(objH3);
                                str31 = "_reason";
                                str32 = "message";
                                str33 = "success";
                                str18 = str50;
                                str19 = str51;
                                str20 = str52;
                                xu2 = xu3;
                                c6982py1 = c6982py3;
                                str21 = str49;
                                c6578oS3 = c6578oS11;
                                str22 = (String) objH3;
                                if (str22 == null) {
                                    if (((C4168fS1) abstractC5506kS3).d.length() > 0) {
                                        str27 = "Image ban gayi thi par abhi gallery me save nahi hui. Wo 7 din tak menu ke 'Meri photos' me rahegi - wahan se download ho jayegi, aur agli baar main khud bhi save karne ki koshish karungi.";
                                    } else {
                                        str27 = "Edit ban gaya tha par gallery me save nahi hua — isliye abhi koi edited photo NAHI hai.";
                                    }
                                    jSONObject = new JSONObject();
                                    jSONObject.put(str33, false);
                                    jSONObject.put(str32, str27);
                                    if (!AbstractC8011tn2.o("error")) {
                                        jSONObject.put(str31, "error");
                                    }
                                    AbstractC9121xx0.a.remove(str17);
                                    return jSONObject;
                                }
                                if (c6578oS3.c) {
                                    executorC8203uX = AbstractC5651l00.b;
                                    c3772dz0 = new C3772dz0(c5646kz5, str21, null);
                                    c3237bz1.R = c5646kz5;
                                    c3237bz1.S = str20;
                                    c3237bz1.T = str19;
                                    c3237bz1.U = str18;
                                    c3237bz1.V = str17;
                                    c3237bz1.W = c6578oS3;
                                    c3237bz1.X = c6982py1;
                                    c3237bz1.Y = str22;
                                    c3237bz1.Z = null;
                                    c3237bz1.f0 = 6;
                                    if (AbstractC5030if3.h(executorC8203uX, c3772dz0, c3237bz1) == xu2) {
                                        return xu2;
                                    }
                                    str25 = str22;
                                    str26 = str17;
                                    c5646kz7 = c5646kz5;
                                    c6578oS4 = c6578oS3;
                                    str24 = str26;
                                    str23 = str25;
                                    c6982py2 = c6982py1;
                                    c5646kz6 = c5646kz7;
                                } else {
                                    c6982py2 = c6982py1;
                                    c6578oS4 = c6578oS3;
                                    c5646kz6 = c5646kz5;
                                    str23 = str22;
                                    str24 = str17;
                                }
                                String str317 = str18;
                                C2296Wb2 c2296Wb6 = c6982py2.b;
                                String str318 = c6578oS4.b;
                                c3237bz1.R = str24;
                                c3237bz1.S = null;
                                c3237bz1.T = null;
                                c3237bz1.U = null;
                                c3237bz1.V = null;
                                c3237bz1.W = null;
                                c3237bz1.X = null;
                                c3237bz1.Y = null;
                                c3237bz1.Z = null;
                                c3237bz1.f0 = 7;
                                objH3 = c5646kz6.f(str23, c2296Wb6, "meri apni photo service", str19, str20, str317, str318, c3237bz1);
                                if (objH3 == xu2) {
                                    return xu2;
                                }
                                str28 = str24;
                                AbstractC9121xx0.a.remove(str28);
                                return objH3;
                            } catch (Throwable th3) {
                                th = th3;
                                obj2 = str17;
                                AbstractC9121xx0.a.remove(obj2);
                                throw th;
                            }
                        case 6:
                            str25 = (String) c3237bz1.Y;
                            c6982py1 = (C6982py0) c3237bz1.X;
                            c6578oS3 = (C6578oS1) c3237bz1.W;
                            str26 = (String) c3237bz1.V;
                            str18 = (String) c3237bz1.U;
                            str19 = (String) c3237bz1.T;
                            str20 = (String) c3237bz1.S;
                            c5646kz7 = (C5646kz0) c3237bz1.R;
                            Gg3.i(objH3);
                            xu2 = xu3;
                            c6578oS4 = c6578oS3;
                            str24 = str26;
                            str23 = str25;
                            c6982py2 = c6982py1;
                            c5646kz6 = c5646kz7;
                            String str319 = str18;
                            C2296Wb2 c2296Wb7 = c6982py2.b;
                            String str3110 = c6578oS4.b;
                            c3237bz1.R = str24;
                            c3237bz1.S = null;
                            c3237bz1.T = null;
                            c3237bz1.U = null;
                            c3237bz1.V = null;
                            c3237bz1.W = null;
                            c3237bz1.X = null;
                            c3237bz1.Y = null;
                            c3237bz1.Z = null;
                            c3237bz1.f0 = 7;
                            objH3 = c5646kz6.f(str23, c2296Wb7, "meri apni photo service", str19, str20, str319, str3110, c3237bz1);
                            if (objH3 == xu2) {
                                return xu2;
                            }
                            str28 = str24;
                            AbstractC9121xx0.a.remove(str28);
                            return objH3;
                        case 7:
                            str28 = (String) c3237bz1.R;
                            Gg3.i(objH3);
                            AbstractC9121xx0.a.remove(str28);
                            return objH3;
                        case 8:
                            z5 = c3237bz1.b0;
                            c6578oS1 = (C6578oS1) c3237bz1.W;
                            String str53 = (String) c3237bz1.V;
                            str16 = (String) c3237bz1.U;
                            String str54 = (String) c3237bz1.T;
                            c2378Ww2 = (C2378Ww0) c3237bz1.S;
                            c5646kz3 = (C5646kz0) c3237bz1.R;
                            Gg3.i(objH3);
                            ((OU1) objH3).getClass();
                            str12 = str53;
                            str10 = "message";
                            str13 = str54;
                            xu = xu3;
                            str11 = "success";
                            if (c6578oS1.a == 3) {
                                String str3111 = c6578oS1.b;
                                jSONObject2 = new JSONObject();
                                jSONObject2.put(str11, false);
                                jSONObject2.put(str10, str3111);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    jSONObject2.put(str31, "blocked_by_policy");
                                }
                                AbstractC9121xx0.a.remove(str16);
                                return jSONObject2;
                            }
                            c3237bz1.R = c5646kz3;
                            c3237bz1.S = str16;
                            c3237bz1.T = str12;
                            c3237bz1.U = c6578oS1;
                            c3237bz1.V = null;
                            c3237bz1.W = null;
                            c3237bz1.f0 = 9;
                            objH3 = c5646kz3.k(c2378Ww2, str13, z5, c3237bz1);
                            if (objH3 == xu) {
                                return xu;
                            }
                            c5646kz8 = c5646kz3;
                            jSONObjectN = (JSONObject) objH3;
                            if (c6578oS1.d) {
                                executorC8203uX2 = AbstractC5651l00.b;
                                c4040ez0 = new C4040ez0(c5646kz8, str12, null);
                                c3237bz1.R = c5646kz8;
                                c3237bz1.S = str16;
                                c3237bz1.T = str12;
                                c3237bz1.U = c6578oS1;
                                c3237bz1.V = jSONObjectN;
                                c3237bz1.f0 = 10;
                                if (AbstractC5030if3.h(executorC8203uX2, c4040ez0, c3237bz1) == xu) {
                                    return xu;
                                }
                                str30 = str16;
                                str29 = str12;
                                str16 = str30;
                            } else {
                                str29 = str12;
                            }
                            c5646kz9 = c5646kz8;
                            if (c6578oS1.e) {
                                executorC8203uX3 = AbstractC5651l00.b;
                                c4308fz0 = new C4308fz0(c5646kz9, str29, null);
                                c3237bz1.R = c5646kz9;
                                c3237bz1.S = str16;
                                c3237bz1.T = c6578oS1;
                                c3237bz1.U = jSONObjectN;
                                c3237bz1.V = null;
                                c3237bz1.f0 = 11;
                                if (AbstractC5030if3.h(executorC8203uX3, c4308fz0, c3237bz1) == xu) {
                                    return xu;
                                }
                            }
                            length = c6578oS1.f.length();
                            string2 = c6578oS1.b;
                            if (length > 0) {
                                string2 = AbstractC5868ln2.s0(string2 + " " + c6578oS1.f).toString();
                            }
                            if (string2.length() != 0) {
                                c5646kz9.getClass();
                                jSONObjectN = n(string2, jSONObjectN);
                            }
                            AbstractC9121xx0.a.remove(str16);
                            return jSONObjectN;
                        case 9:
                            C6578oS1 c6578oS12 = (C6578oS1) c3237bz1.U;
                            String str55 = (String) c3237bz1.T;
                            String str56 = (String) c3237bz1.S;
                            C5646kz0 c5646kz12 = (C5646kz0) c3237bz1.R;
                            try {
                                Gg3.i(objH3);
                                xu = xu3;
                                str16 = str56;
                                c5646kz8 = c5646kz12;
                                str11 = "success";
                                str12 = str55;
                                c6578oS1 = c6578oS12;
                                jSONObjectN = (JSONObject) objH3;
                                if (c6578oS1.d) {
                                    executorC8203uX2 = AbstractC5651l00.b;
                                    c4040ez0 = new C4040ez0(c5646kz8, str12, null);
                                    c3237bz1.R = c5646kz8;
                                    c3237bz1.S = str16;
                                    c3237bz1.T = str12;
                                    c3237bz1.U = c6578oS1;
                                    c3237bz1.V = jSONObjectN;
                                    c3237bz1.f0 = 10;
                                    if (AbstractC5030if3.h(executorC8203uX2, c4040ez0, c3237bz1) == xu) {
                                        return xu;
                                    }
                                    str30 = str16;
                                    str29 = str12;
                                    str16 = str30;
                                } else {
                                    str29 = str12;
                                }
                                c5646kz9 = c5646kz8;
                                if (c6578oS1.e) {
                                    executorC8203uX3 = AbstractC5651l00.b;
                                    c4308fz0 = new C4308fz0(c5646kz9, str29, null);
                                    c3237bz1.R = c5646kz9;
                                    c3237bz1.S = str16;
                                    c3237bz1.T = c6578oS1;
                                    c3237bz1.U = jSONObjectN;
                                    c3237bz1.V = null;
                                    c3237bz1.f0 = 11;
                                    if (AbstractC5030if3.h(executorC8203uX3, c4308fz0, c3237bz1) == xu) {
                                        return xu;
                                    }
                                }
                                length = c6578oS1.f.length();
                                string2 = c6578oS1.b;
                                if (length > 0) {
                                    string2 = AbstractC5868ln2.s0(string2 + " " + c6578oS1.f).toString();
                                }
                                if (string2.length() != 0) {
                                    c5646kz9.getClass();
                                    jSONObjectN = n(string2, jSONObjectN);
                                }
                                AbstractC9121xx0.a.remove(str16);
                                return jSONObjectN;
                            } catch (Throwable th4) {
                                th = th4;
                                obj2 = str56;
                                AbstractC9121xx0.a.remove(obj2);
                                throw th;
                            }
                        case 10:
                            jSONObjectN = (JSONObject) c3237bz1.V;
                            c6578oS1 = (C6578oS1) c3237bz1.U;
                            str12 = (String) c3237bz1.T;
                            str30 = (String) c3237bz1.S;
                            c5646kz8 = (C5646kz0) c3237bz1.R;
                            Gg3.i(objH3);
                            xu = xu3;
                            str11 = "success";
                            str29 = str12;
                            str16 = str30;
                            c5646kz9 = c5646kz8;
                            if (c6578oS1.e) {
                                executorC8203uX3 = AbstractC5651l00.b;
                                c4308fz0 = new C4308fz0(c5646kz9, str29, null);
                                c3237bz1.R = c5646kz9;
                                c3237bz1.S = str16;
                                c3237bz1.T = c6578oS1;
                                c3237bz1.U = jSONObjectN;
                                c3237bz1.V = null;
                                c3237bz1.f0 = 11;
                                if (AbstractC5030if3.h(executorC8203uX3, c4308fz0, c3237bz1) == xu) {
                                    return xu;
                                }
                            }
                            length = c6578oS1.f.length();
                            string2 = c6578oS1.b;
                            if (length > 0) {
                                string2 = AbstractC5868ln2.s0(string2 + " " + c6578oS1.f).toString();
                            }
                            if (string2.length() != 0) {
                                c5646kz9.getClass();
                                jSONObjectN = n(string2, jSONObjectN);
                            }
                            AbstractC9121xx0.a.remove(str16);
                            return jSONObjectN;
                        case 11:
                            jSONObjectN = (JSONObject) c3237bz1.U;
                            C6578oS1 c6578oS13 = (C6578oS1) c3237bz1.T;
                            String str57 = (String) c3237bz1.S;
                            c5646kz9 = (C5646kz0) c3237bz1.R;
                            Gg3.i(objH3);
                            str16 = str57;
                            c6578oS1 = c6578oS13;
                            str11 = "success";
                            length = c6578oS1.f.length();
                            string2 = c6578oS1.b;
                            if (length > 0) {
                                string2 = AbstractC5868ln2.s0(string2 + " " + c6578oS1.f).toString();
                            }
                            if (string2.length() != 0) {
                                c5646kz9.getClass();
                                jSONObjectN = n(string2, jSONObjectN);
                            }
                            AbstractC9121xx0.a.remove(str16);
                            return jSONObjectN;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                obj2 = r6;
            }
        } catch (Throwable th7) {
            th = th7;
            obj2 = obj;
        }
    }
}
