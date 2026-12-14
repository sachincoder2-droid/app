package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ax0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2962ax0 {
    public static final int[] c = {90, 75, 60};
    public static final List d = AbstractC6820pM.i("google/gemini-3.1-flash-image", "google/gemini-2.5-flash-image");
    public static final C0432Ed1 e;
    public final C6174mx0 a;
    public final Context b;

    static {
        Pattern pattern = C0432Ed1.d;
        e = AbstractC2983b13.b("application/json; charset=utf-8");
    }

    public C2962ax0(Context context, C6174mx0 c6174mx0) {
        this.a = c6174mx0;
        this.b = context.getApplicationContext();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object a(C2962ax0 c2962ax0, InterfaceC4174fU interfaceC4174fU) {
        C2586Yw0 c2586Yw0;
        Object nu1;
        C5412k6 c5412k6;
        c2962ax0.getClass();
        if (interfaceC4174fU instanceof C2586Yw0) {
            c2586Yw0 = (C2586Yw0) interfaceC4174fU;
            int i = c2586Yw0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2586Yw0.U = i - Integer.MIN_VALUE;
            } else {
                c2586Yw0 = new C2586Yw0(c2962ax0, interfaceC4174fU);
            }
        } else {
            c2586Yw0 = new C2586Yw0(c2962ax0, interfaceC4174fU);
        }
        Object obj = c2586Yw0.S;
        XU xu = XU.O;
        int i2 = c2586Yw0.U;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                C2482Xw0 c2482Xw0E = c2962ax0.e();
                if (c2482Xw0E != null) {
                    return c2482Xw0E;
                }
                Context context = c2962ax0.b;
                C5412k6 c5412k6C = AbstractC8646w93.c(context);
                if (AbstractC5868ln2.x(c5412k6C.b, "openrouter.ai", true)) {
                    c2586Yw0.R = c5412k6C;
                    c2586Yw0.U = 1;
                    Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C5885ls(context, 1, null), c2586Yw0);
                    if (objH == xu) {
                        return xu;
                    }
                    obj = objH;
                    c5412k6 = c5412k6C;
                } else {
                    nu1 = null;
                }
                if (nu1 instanceof NU1) {
                    return null;
                }
                return nu1;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5412k6 = c2586Yw0.R;
            Gg3.i(obj);
            String string = AbstractC5868ln2.s0((String) obj).toString();
            if (string.length() > 0) {
                nu1 = new C2482Xw0(AbstractC5868ln2.v0(AbstractC5868ln2.s0(c5412k6.b).toString(), '/'), string);
            } else {
                nu1 = null;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x035e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0361  */
    /* JADX WARN: Code duplicated, block: B:131:0x0365  */
    /* JADX WARN: Code duplicated, block: B:133:0x0370  */
    /* JADX WARN: Code duplicated, block: B:136:0x0377  */
    /* JADX WARN: Code duplicated, block: B:139:0x037f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0385  */
    /* JADX WARN: Code duplicated, block: B:144:0x038e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0396  */
    /* JADX WARN: Code duplicated, block: B:150:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:177:0x041d  */
    /* JADX WARN: Code duplicated, block: B:191:0x043b  */
    /* JADX WARN: Code duplicated, block: B:252:0x0434 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x037d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x02e5  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC3764dx0 b(C2962ax0 c2962ax0, C2482Xw0 c2482Xw0, String str, String str2) throws JSONException {
        C3230bx0 c3230bx0;
        JSONObject jSONObjectQ;
        String str3;
        String str4;
        String str5;
        C5911ly1 c5911ly1;
        LinkedHashSet linkedHashSet;
        Object nu1;
        Object objOpt;
        String strI;
        JSONArray jSONArray;
        int length;
        int i;
        String strI2;
        JSONObject jSONObjectOptJSONObject;
        AbstractC3959ef3 abstractC3959ef3F;
        AbstractC3959ef3 c1754Qw0;
        C1442Nw0 c1442Nw0;
        JSONObject jSONObjectOptJSONObject2;
        Throwable th;
        byte[] bArr;
        Throwable th2;
        byte[] bArr2;
        byte[] bArr3;
        C2482Xw0 c2482Xw1 = c2482Xw0;
        c2962ax0.getClass();
        String str6 = "";
        S72.g.getClass();
        String str7 = c2482Xw1.b;
        boolean zF = C3809e62.f(str7);
        EnumC5638kx0 enumC5638kx0 = EnumC5638kx0.R;
        if (!zF) {
            return new C3230bx0("OpenRouter key galat hai — usme space ya line break hai", enumC5638kx0);
        }
        c2962ax0.a.getClass();
        String str8 = "openrouter-edit";
        long jB = C6174mx0.b("openrouter-edit");
        EnumC5638kx0 enumC5638kx1 = EnumC5638kx0.P;
        if (jB > 0) {
            return new C3230bx0(AbstractC2951au1.f(jB / ((long) 1000), "rate limit (", "s baaki)"), enumC5638kx1);
        }
        AbstractC8011tn2.o("image/jpeg");
        String strConcat = "data:image/jpeg;base64,".concat(str2);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = d.iterator();
        while (it.hasNext()) {
            String str9 = (String) it.next();
            int[] iArrD = AbstractC0094Ax.D(2);
            int length2 = iArrD.length;
            int i2 = 0;
            while (i2 < length2) {
                int i3 = iArrD[i2];
                int iC = AbstractC0094Ax.C(i3);
                String str10 = str6;
                Iterator it2 = it;
                int[] iArr = iArrD;
                int i4 = length2;
                EnumC5638kx0 enumC5638kx2 = enumC5638kx1;
                String str11 = str8;
                if (iC == 0) {
                    jSONObjectQ = AbstractC0094Ax.q("model", str9, "prompt", str);
                    JSONArray jSONArray2 = new JSONArray();
                    JSONObject jSONObjectJ = AbstractC6079mb1.j("type", "image_url");
                    jSONObjectJ.put("image_url", new JSONObject().put("url", strConcat));
                    jSONObjectQ.put("input_references", jSONArray2.put(jSONObjectJ));
                } else {
                    if (iC != 1) {
                        throw new C6288nN();
                    }
                    jSONObjectQ = AbstractC6079mb1.j("model", str9);
                    jSONObjectQ.put("modalities", new JSONArray().put("image").put("text"));
                    JSONArray jSONArray3 = new JSONArray();
                    JSONObject jSONObjectJ2 = AbstractC6079mb1.j("role", "user");
                    JSONArray jSONArray4 = new JSONArray();
                    jSONArray4.put(new JSONObject().put("type", "text").put("text", str));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", "image_url");
                    jSONObject.put("image_url", new JSONObject().put("url", strConcat));
                    jSONArray4.put(jSONObject);
                    jSONObjectJ2.put("content", jSONArray4);
                    jSONObjectQ.put("messages", jSONArray3.put(jSONObjectJ2));
                }
                String strH = NK.h(new StringBuilder(), c2482Xw1.a, i3 == 1 ? "/images" : "/chat/completions");
                try {
                    KT1 kt1 = new KT1();
                    kt1.f(strH);
                    kt1.c.g("Authorization", "Bearer " + str7);
                    kt1.c.g("Content-Type", "application/json");
                    String string = jSONObjectQ.toString();
                    C0432Ed1 c0432Ed1D = e;
                    Charset charset = SD.a;
                    if (c0432Ed1D != null) {
                        Charset charsetA = c0432Ed1D.a(null);
                        if (charsetA == null) {
                            Pattern pattern = C0432Ed1.d;
                            c0432Ed1D = AbstractC2983b13.d(c0432Ed1D + "; charset=utf-8");
                        } else {
                            charset = charsetA;
                        }
                    }
                    byte[] bytes = string.getBytes(charset);
                    int length3 = bytes.length;
                    str5 = str9;
                    str3 = "content";
                    str4 = str7;
                    try {
                        AbstractC5471kJ2.c(bytes.length, 0, length3);
                        kt1.d("POST", new NT1(c0432Ed1D, length3, bytes, 0));
                        GU1 gu1F = C6174mx0.e.b(kt1.a()).f();
                        try {
                            Integer numValueOf = Integer.valueOf(gu1F.R);
                            C6026mO1 c6026mO1 = gu1F.U;
                            String strY = c6026mO1 != null ? c6026mO1.y() : null;
                            if (strY == null) {
                                strY = str10;
                            }
                            c5911ly1 = new C5911ly1(numValueOf, strY);
                            AbstractC8254uh3.a(gu1F, null);
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                AbstractC8254uh3.a(gu1F, th3);
                                throw th4;
                            }
                        }
                    } catch (Exception unused) {
                        c5911ly1 = null;
                    }
                } catch (Exception unused2) {
                    str3 = "content";
                    str4 = str7;
                    str5 = str9;
                }
                if (c5911ly1 == null) {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("IMAGE edit openrouter/" + AbstractC0707Gu0.r(i3).toLowerCase(Locale.ROOT) + " " + str5 + " -> no reply");
                    return new C3230bx0("network", EnumC5638kx0.Q);
                }
                String str12 = str5;
                int iIntValue = ((Number) c5911ly1.O).intValue();
                String str13 = (String) c5911ly1.P;
                File file2 = AbstractC3806e6.a;
                StringBuilder sbN = AbstractC0094Ax.n("IMAGE edit openrouter/", AbstractC0707Gu0.r(i3).toLowerCase(Locale.ROOT), " ", str12, " -> HTTP ");
                sbN.append(iIntValue);
                AbstractC3806e6.c(sbN.toString());
                if (iIntValue == 429) {
                    C6174mx0.d.put(str11, Long.valueOf(System.currentTimeMillis() + 90000));
                    return new C3230bx0(AbstractC4495gf3.b(iIntValue, str13), enumC5638kx2);
                }
                switch (iIntValue) {
                    case 401:
                    case 403:
                        C0432Ed1 c0432Ed1 = C6174mx0.c;
                        return new C3230bx0(AbstractC4495gf3.b(iIntValue, str13), enumC5638kx0);
                    case 402:
                        return new C3230bx0("HTTP 402 (OpenRouter credits khatam ya is model ke liye kam)", enumC5638kx0);
                    default:
                        if (200 <= iIntValue && iIntValue < 300) {
                            try {
                                nu1 = new JSONObject(str13);
                            } catch (Throwable th5) {
                                nu1 = new NU1(th5);
                            }
                            if (nu1 instanceof NU1) {
                                nu1 = null;
                            }
                            JSONObject jSONObject2 = (JSONObject) nu1;
                            if (jSONObject2 == null) {
                                linkedHashSet = linkedHashSet2;
                                linkedHashSet.add("bad JSON");
                            } else {
                                linkedHashSet = linkedHashSet2;
                                if (i3 == 1) {
                                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("data");
                                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(0) : null;
                                    if (jSONObjectOptJSONObject3 != null) {
                                        String strI3 = AbstractC4227ff3.i("b64_json", jSONObjectOptJSONObject3);
                                        if (!(!AbstractC8011tn2.o(strI3))) {
                                            strI3 = null;
                                        }
                                        if (strI3 != null) {
                                            c1754Qw0 = new C1546Ow0(AbstractC4227ff3.h(strI3));
                                        } else {
                                            String strI4 = AbstractC4227ff3.i("url", jSONObjectOptJSONObject3);
                                            if (AbstractC8011tn2.o(strI4)) {
                                                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("image_url");
                                                String strI5 = jSONObjectOptJSONObject4 != null ? AbstractC4227ff3.i("url", jSONObjectOptJSONObject4) : null;
                                                strI4 = strI5 == null ? str10 : strI5;
                                            }
                                            if (!AbstractC8011tn2.o(strI4)) {
                                                c1754Qw0 = AbstractC4227ff3.d(strI4);
                                            } else {
                                                c1754Qw0 = new C1442Nw0(AbstractC4227ff3.b(jSONObject2));
                                            }
                                        }
                                    } else {
                                        c1754Qw0 = new C1442Nw0(AbstractC4227ff3.b(jSONObject2));
                                    }
                                } else {
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("choices");
                                    JSONObject jSONObjectOptJSONObject5 = (jSONArrayOptJSONArray2 == null || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject2.optJSONObject("message");
                                    if (jSONObjectOptJSONObject5 == null) {
                                        c1442Nw0 = new C1442Nw0(AbstractC4227ff3.b(jSONObject2));
                                    } else {
                                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject5.optJSONArray("images");
                                        if (jSONArrayOptJSONArray3 != null) {
                                            int length4 = jSONArrayOptJSONArray3.length();
                                            int i5 = 0;
                                            while (true) {
                                                if (i5 < length4) {
                                                    Object objOpt2 = jSONArrayOptJSONArray3.opt(i5);
                                                    if ((objOpt2 instanceof String) && (!AbstractC8011tn2.o((CharSequence) objOpt2))) {
                                                        c1754Qw0 = AbstractC4227ff3.d((String) objOpt2);
                                                    } else {
                                                        AbstractC3959ef3 abstractC3959ef3F2 = AbstractC4227ff3.f(objOpt2 instanceof JSONObject ? (JSONObject) objOpt2 : null);
                                                        if (abstractC3959ef3F2 != null) {
                                                            c1754Qw0 = abstractC3959ef3F2;
                                                        } else {
                                                            i5++;
                                                        }
                                                    }
                                                } else {
                                                    objOpt = jSONObjectOptJSONObject5.opt(str3);
                                                    if (objOpt instanceof String) {
                                                        strI = (String) objOpt;
                                                    } else if (objOpt instanceof JSONArray) {
                                                        jSONArray = (JSONArray) objOpt;
                                                        length = jSONArray.length();
                                                        i = 0;
                                                        strI2 = str10;
                                                        while (true) {
                                                            if (i >= length) {
                                                                strI = strI2;
                                                            } else {
                                                                jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                                                if (jSONObjectOptJSONObject != null) {
                                                                    abstractC3959ef3F = AbstractC4227ff3.f(jSONObjectOptJSONObject);
                                                                    if (abstractC3959ef3F != null) {
                                                                        c1754Qw0 = abstractC3959ef3F;
                                                                    } else if (AbstractC8011tn2.o(strI2)) {
                                                                        strI2 = AbstractC4227ff3.i("text", jSONObjectOptJSONObject);
                                                                    }
                                                                }
                                                                i++;
                                                            }
                                                        }
                                                    } else {
                                                        strI = str10;
                                                    }
                                                    if (AbstractC8011tn2.o(strI)) {
                                                        strI = AbstractC4227ff3.i("refusal", jSONObjectOptJSONObject5);
                                                    }
                                                    if (!AbstractC8011tn2.o(strI)) {
                                                        c1754Qw0 = new C1754Qw0(AbstractC5868ln2.s0(strI).toString());
                                                    } else {
                                                        c1442Nw0 = new C1442Nw0(AbstractC4227ff3.b(jSONObject2));
                                                    }
                                                }
                                            }
                                        } else {
                                            objOpt = jSONObjectOptJSONObject5.opt(str3);
                                            if (objOpt instanceof String) {
                                                strI = (String) objOpt;
                                            } else if (objOpt instanceof JSONArray) {
                                                jSONArray = (JSONArray) objOpt;
                                                length = jSONArray.length();
                                                i = 0;
                                                strI2 = str10;
                                                while (true) {
                                                    if (i >= length) {
                                                        strI = strI2;
                                                    } else {
                                                        jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                                        if (jSONObjectOptJSONObject != null) {
                                                            abstractC3959ef3F = AbstractC4227ff3.f(jSONObjectOptJSONObject);
                                                            if (abstractC3959ef3F != null) {
                                                                c1754Qw0 = abstractC3959ef3F;
                                                            } else if (AbstractC8011tn2.o(strI2)) {
                                                                strI2 = AbstractC4227ff3.i("text", jSONObjectOptJSONObject);
                                                            }
                                                        }
                                                        i++;
                                                    }
                                                }
                                            } else {
                                                strI = str10;
                                            }
                                            if (AbstractC8011tn2.o(strI)) {
                                                strI = AbstractC4227ff3.i("refusal", jSONObjectOptJSONObject5);
                                            }
                                            if (!AbstractC8011tn2.o(strI)) {
                                                c1754Qw0 = new C1754Qw0(AbstractC5868ln2.s0(strI).toString());
                                            } else {
                                                c1442Nw0 = new C1442Nw0(AbstractC4227ff3.b(jSONObject2));
                                            }
                                        }
                                    }
                                    c1754Qw0 = c1442Nw0;
                                }
                                if (c1754Qw0 instanceof C1546Ow0) {
                                    try {
                                        byte[] bArrDecode = Base64.getMimeDecoder().decode(((C1546Ow0) c1754Qw0).a);
                                        bArr3 = bArrDecode.length > 2048 ? bArrDecode : null;
                                    } catch (Exception unused3) {
                                    }
                                    if (bArr3 != null) {
                                        return new C3497cx0(bArr3);
                                    }
                                    linkedHashSet.add("image ka data khaali ya kharab tha");
                                } else {
                                    if (!(c1754Qw0 instanceof C1650Pw0)) {
                                        boolean z = c1754Qw0 instanceof C1754Qw0;
                                        EnumC5638kx0 enumC5638kx3 = EnumC5638kx0.O;
                                        if (z) {
                                            c3230bx0 = new C3230bx0("model ne kaha: ".concat(AbstractC5868ln2.p0(160, ((C1754Qw0) c1754Qw0).a)), enumC5638kx3);
                                        } else if (c1754Qw0 instanceof C1338Mw0) {
                                            c3230bx0 = new C3230bx0("blocked: " + ((C1338Mw0) c1754Qw0).a, enumC5638kx3);
                                        } else if (c1754Qw0 instanceof C1442Nw0) {
                                            String str14 = ((C1442Nw0) c1754Qw0).a;
                                            linkedHashSet.add(str14 != null ? AbstractC5868ln2.p0(140, str14) : "jawab me image nahi thi");
                                        }
                                        return c3230bx0;
                                    }
                                    String str15 = ((C1650Pw0) c1754Qw0).a;
                                    try {
                                        C4273fq1 c4273fq1 = C6174mx0.e;
                                        KT1 kt2 = new KT1();
                                        kt2.f(str15);
                                        GU1 gu1F2 = c4273fq1.b(kt2.a()).f();
                                        try {
                                            C6026mO1 c6026mO2 = gu1F2.U;
                                            if (c6026mO2 != null) {
                                                try {
                                                    byte[] bArrD = c6026mO2.d();
                                                    if (!gu1F2.c() || bArrD.length <= 2048) {
                                                        th = null;
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = bArrD;
                                                        th = null;
                                                    }
                                                } catch (Throwable th6) {
                                                    th2 = th6;
                                                    th = null;
                                                    try {
                                                        throw th2;
                                                    } catch (Throwable th7) {
                                                        AbstractC8254uh3.a(gu1F2, th2);
                                                        throw th7;
                                                    }
                                                }
                                            } else {
                                                th = null;
                                                bArr2 = null;
                                            }
                                            try {
                                                AbstractC8254uh3.a(gu1F2, th);
                                                bArr = bArr2;
                                            } catch (Exception unused4) {
                                                bArr = th;
                                                if (bArr != 0) {
                                                    return new C3497cx0(bArr);
                                                }
                                                linkedHashSet.add("image ka link khula nahi");
                                                it = it2;
                                                i2++;
                                                linkedHashSet2 = linkedHashSet;
                                                str9 = str12;
                                                str6 = str10;
                                                iArrD = iArr;
                                                length2 = i4;
                                                enumC5638kx1 = enumC5638kx2;
                                                str8 = str11;
                                                enumC5638kx0 = enumC5638kx0;
                                                str7 = str4;
                                                c2482Xw1 = c2482Xw0;
                                                str = str;
                                            }
                                        } catch (Throwable th8) {
                                            th = null;
                                            th2 = th8;
                                        }
                                    } catch (Exception unused5) {
                                        th = null;
                                    }
                                    if (bArr != 0) {
                                        return new C3497cx0(bArr);
                                    }
                                    linkedHashSet.add("image ka link khula nahi");
                                }
                            }
                            it = it2;
                            i2++;
                            linkedHashSet2 = linkedHashSet;
                            str9 = str12;
                            str6 = str10;
                            iArrD = iArr;
                            length2 = i4;
                            enumC5638kx1 = enumC5638kx2;
                            str8 = str11;
                            enumC5638kx0 = enumC5638kx0;
                            str7 = str4;
                            c2482Xw1 = c2482Xw0;
                            str = str;
                        } else {
                            linkedHashSet = linkedHashSet2;
                            C0432Ed1 c0432Ed2 = C6174mx0.c;
                            linkedHashSet.add(AbstractC4495gf3.b(iIntValue, str13));
                        }
                        it = it2;
                        i2++;
                        linkedHashSet2 = linkedHashSet;
                        str9 = str12;
                        str6 = str10;
                        iArrD = iArr;
                        length2 = i4;
                        enumC5638kx1 = enumC5638kx2;
                        str8 = str11;
                        enumC5638kx0 = enumC5638kx0;
                        str7 = str4;
                        c2482Xw1 = c2482Xw0;
                        str = str;
                        break;
                }
            }
            c2482Xw1 = c2482Xw0;
        }
        EnumC5638kx0 enumC5638kx4 = enumC5638kx0;
        String strQ = AbstractC6552oM.Q(linkedHashSet2, " | ", null, null, null, 62);
        if (AbstractC8011tn2.o(strQ)) {
            strQ = "koi jawab nahi";
        }
        c3230bx0 = new C3230bx0(strQ, enumC5638kx4);
        return c3230bx0;
    }

    public static Bitmap c(byte[] bArr) {
        Object nu1;
        float f;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            return null;
        }
        int i = 1;
        while (true) {
            int i2 = i * 2;
            if (Math.max(options.outWidth, options.outHeight) / i2 < 1536) {
                break;
            }
            i = i2;
        }
        int length = bArr.length;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        try {
            int attributeInt = new ExifInterface(new ByteArrayInputStream(bArr)).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                f = 180.0f;
            } else if (attributeInt != 6) {
                f = attributeInt != 8 ? 0.0f : 270.0f;
            } else {
                f = 90.0f;
            }
            nu1 = Float.valueOf(f);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object objValueOf = Float.valueOf(0.0f);
        if (nu1 instanceof NU1) {
            nu1 = objValueOf;
        }
        float fFloatValue = ((Number) nu1).floatValue();
        float fMin = Math.min(1.0f, 1536.0f / Math.max(bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight()));
        if (fFloatValue == 0.0f && fMin >= 1.0f) {
            return bitmapDecodeByteArray;
        }
        Matrix matrix = new Matrix();
        if (fMin < 1.0f) {
            matrix.postScale(fMin, fMin);
        }
        if (fFloatValue != 0.0f) {
            matrix.postRotate(fFloatValue);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, true);
        if (bitmapCreateBitmap != bitmapDecodeByteArray) {
            bitmapDecodeByteArray.recycle();
        }
        return bitmapCreateBitmap;
    }

    public static byte[] d(Bitmap bitmap) {
        int[] iArr = c;
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((bitmap.getHeight() * bitmap.getWidth()) / 4);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC8254uh3.a(byteArrayOutputStream, null);
                if (byteArray.length == 0) {
                    return null;
                }
                int length = byteArray.length;
                if (1 <= length && length < 4194305) {
                    return byteArray;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        }
        return null;
    }

    public final C2482Xw0 e() {
        Object next;
        Iterator it = this.a.k().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C0615Fx0 c0615Fx0 = (C0615Fx0) next;
            if (AbstractC2894ag3.b(c0615Fx0.c, "openai") && AbstractC5868ln2.x(c0615Fx0.d, "openrouter.ai", true) && (!AbstractC8011tn2.o(c0615Fx0.e))) {
                break;
            }
        }
        C0615Fx0 c0615Fx1 = (C0615Fx0) next;
        if (c0615Fx1 != null) {
            return new C2482Xw0(AbstractC5868ln2.v0(AbstractC5868ln2.s0(c0615Fx1.d).toString(), '/'), AbstractC5868ln2.s0(c0615Fx1.e).toString());
        }
        return null;
    }

    public final boolean f() {
        Object nu1;
        if (e() != null) {
            return true;
        }
        Context context = this.b;
        try {
            nu1 = Boolean.valueOf(AbstractC5868ln2.x(AbstractC8646w93.c(context).b, "openrouter.ai", true) && S72.g.d(context).r());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }
}
