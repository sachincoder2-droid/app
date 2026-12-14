package defpackage;

import androidx.security.crypto.MasterKey;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Qv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1750Qv0 {
    public C2020Tk2 A;
    public final C2053Tt B;
    public final C0399Dv0 C;
    public final HashMap D;
    public volatile InterfaceC0139Bi0 E;
    public final File a;
    public final InterfaceC2319Wh1 b;
    public final InterfaceC0035Ai0 c;
    public final InterfaceC0139Bi0 d;
    public final WU e;
    public final QU f;
    public final long g;
    public final long h;
    public final long i;
    public final C0772Hk1 j;
    public final LinkedHashMap k;
    public final C2561Yq l;
    public C3869eK2 m;
    public String n;
    public final LinkedHashSet o;
    public final HashMap p;
    public boolean q;
    public long r;
    public volatile int s;
    public volatile int t;
    public final Object u;
    public volatile InterfaceC2799aK2 v;
    public C2020Tk2 w;
    public C2020Tk2 x;
    public String y;
    public final Object z;

    public C1750Qv0(File file, InterfaceC2319Wh1 interfaceC2319Wh1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, C3639dU c3639dU, int i) {
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        long j = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 400L : 0L;
        this.a = file;
        this.b = interfaceC2319Wh1;
        this.c = interfaceC0035Ai0;
        this.d = interfaceC0139Bi0;
        this.e = c3639dU;
        this.f = executorC8203uX;
        this.g = 600000L;
        this.h = 60000L;
        this.i = j;
        this.j = AbstractC9162y53.a();
        this.k = new LinkedHashMap();
        this.l = new C2561Yq();
        this.o = new LinkedHashSet();
        this.p = new HashMap();
        this.u = new Object();
        this.z = new Object();
        this.B = Og3.a(-1, 0, 6);
        AbstractC5030if3.f(c3639dU, executorC8203uX, 0, new C8577vv0(this, null), 2);
        this.C = new C0399Dv0(16, 0.75f, true);
        this.D = new HashMap();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027a A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x027f A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0288 A[Catch: all -> 0x030c, LOOP:4: B:103:0x0286->B:104:0x0288, LOOP_END, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x029e A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02a4 A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02ab A[Catch: all -> 0x030c, LOOP:5: B:109:0x02a9->B:110:0x02ab, LOOP_END, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02e0 A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x031c  */
    /* JADX WARN: Code duplicated, block: B:121:0x031f  */
    /* JADX WARN: Code duplicated, block: B:125:0x032c A[Catch: all -> 0x0341, TryCatch #0 {all -> 0x0341, blocks: (B:123:0x0328, B:125:0x032c, B:126:0x032f, B:128:0x0333, B:130:0x0339), top: B:174:0x0328 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0333 A[Catch: all -> 0x0341, TryCatch #0 {all -> 0x0341, blocks: (B:123:0x0328, B:125:0x032c, B:126:0x032f, B:128:0x0333, B:130:0x0339), top: B:174:0x0328 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x033d  */
    /* JADX WARN: Code duplicated, block: B:136:0x034b A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x035b A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0362  */
    /* JADX WARN: Code duplicated, block: B:146:0x0395  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:157:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:176:0x00d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x03dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0345 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:47:0x0105  */
    /* JADX WARN: Code duplicated, block: B:51:0x011f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0137 A[Catch: all -> 0x0168, TryCatch #4 {all -> 0x0168, blocks: (B:52:0x0120, B:53:0x0131, B:55:0x0137, B:57:0x0150, B:62:0x0170), top: B:182:0x0120 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0150 A[Catch: all -> 0x0168, TryCatch #4 {all -> 0x0168, blocks: (B:52:0x0120, B:53:0x0131, B:55:0x0137, B:57:0x0150, B:62:0x0170), top: B:182:0x0120 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x016b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0170 A[Catch: all -> 0x0168, TRY_LEAVE, TryCatch #4 {all -> 0x0168, blocks: (B:52:0x0120, B:53:0x0131, B:55:0x0137, B:57:0x0150, B:62:0x0170), top: B:182:0x0120 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0187  */
    /* JADX WARN: Code duplicated, block: B:69:0x019d  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x0236  */
    /* JADX WARN: Code duplicated, block: B:93:0x023d A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0247 A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0272 A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:91:0x0239, B:93:0x023d, B:94:0x0241, B:96:0x0247, B:98:0x0272, B:100:0x027a, B:102:0x027f, B:104:0x0288, B:107:0x029e, B:111:0x02cc, B:113:0x02e0, B:114:0x02ea, B:108:0x02a4, B:110:0x02ab, B:118:0x0310, B:119:0x031b, B:133:0x0341, B:134:0x0345, B:136:0x034b, B:138:0x035b, B:140:0x0363, B:142:0x0376, B:143:0x0383), top: B:184:0x0239 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x03c4 -> B:154:0x03c7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:102:0x027f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.C1750Qv0 r31, defpackage.InterfaceC4174fU r32) {
        /*
            Method dump skipped, instruction units count: 1090
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1750Qv0.a(Qv0, fU):java.lang.Object");
    }

    public static final void b(C1750Qv0 c1750Qv0) throws JSONException, IOException {
        EnumC5024ie1 enumC5024ie1;
        if (c1750Qv0.q) {
            return;
        }
        c1750Qv0.q = true;
        File file = c1750Qv0.a;
        file.mkdirs();
        C3440cj c3440cjK = Bb3.k(new File(file, "index.json"), C0283Cs0.X);
        if (c3440cjK.b == 4) {
            c1750Qv0.d.k("MEMSEARCH state unreadable: starting empty, the store's reconcile fills it");
        }
        String str = c3440cjK.a;
        if (str != null) {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("items");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                String string = jSONArray2.getString(1);
                EnumC5024ie1[] enumC5024ie1ArrValues = EnumC5024ie1.values();
                int length2 = enumC5024ie1ArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        enumC5024ie1 = null;
                        break;
                    }
                    EnumC5024ie1 enumC5024ie2 = enumC5024ie1ArrValues[i2];
                    if (AbstractC2894ag3.b(enumC5024ie2.O, string)) {
                        enumC5024ie1 = enumC5024ie2;
                        break;
                    }
                    i2++;
                }
                if (enumC5024ie1 != null) {
                    c1750Qv0.q(jSONArray2.getLong(0), jSONArray2.getString(3), enumC5024ie1, jSONArray2.getLong(2));
                }
            }
        }
        c1750Qv0.h(true);
        c1750Qv0.f();
    }

    public static final boolean c(C1750Qv0 c1750Qv0, long j) throws IOException {
        if (((C8845wv0) c1750Qv0.k.remove(Long.valueOf(j))) == null) {
            return false;
        }
        c1750Qv0.l.c(j);
        C3869eK2 c3869eK2 = c1750Qv0.m;
        if (c3869eK2 != null) {
            c3869eK2.e(j);
        }
        c1750Qv0.o.remove(Long.valueOf(j));
        c1750Qv0.p.remove(Long.valueOf(j));
        return true;
    }

    public static final String d(C1750Qv0 c1750Qv0) {
        JSONArray jSONArray = new JSONArray();
        for (C8845wv0 c8845wv0 : c1750Qv0.k.values()) {
            jSONArray.put(new JSONArray().put(c8845wv0.a).put(c8845wv0.b.O).put(c8845wv0.c).put(c8845wv0.d));
        }
        return new JSONObject().put("v", 1).put("items", jSONArray).toString();
    }

    public final C5911ly1 e() {
        File file = this.a;
        return new C5911ly1(Long.valueOf(new File(file, "index.json").length()), Long.valueOf(new File(file, "vectors.bin").length()));
    }

    public final void f() {
        this.s = this.k.size();
        this.t = this.m != null ? this.o.size() : 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(InterfaceC4174fU interfaceC4174fU) {
        C0087Av0 c0087Av0;
        C1750Qv0 c1750Qv0;
        if (interfaceC4174fU instanceof C0087Av0) {
            c0087Av0 = (C0087Av0) interfaceC4174fU;
            int i = c0087Av0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0087Av0.U = i - Integer.MIN_VALUE;
            } else {
                c0087Av0 = new C0087Av0(this, interfaceC4174fU);
            }
        } else {
            c0087Av0 = new C0087Av0(this, interfaceC4174fU);
        }
        Object objH = c0087Av0.S;
        XU xu = XU.O;
        int i2 = c0087Av0.U;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                c1750Qv0 = c0087Av0.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        C0295Cv0 c0295Cv0 = new C0295Cv0(this, null);
        c0087Av0.R = this;
        c0087Av0.U = 1;
        objH = AbstractC5030if3.h(this.f, c0295Cv0, c0087Av0);
        if (objH == xu) {
            return xu;
        }
        c1750Qv0 = this;
        String str = (String) objH;
        if (str == null) {
            return ug2;
        }
        QU qu = c1750Qv0.f;
        C0191Bv0 c0191Bv0 = new C0191Bv0(null, c1750Qv0, str);
        c0087Av0.R = null;
        c0087Av0.U = 2;
        return AbstractC5030if3.h(qu, c0191Bv0, c0087Av0) == xu ? xu : ug2;
    }

    public final void h(boolean z) throws IOException {
        Object nu1;
        Object nu2;
        C3869eK2 c3869eK2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || this.v == null) {
            if (z || jCurrentTimeMillis - this.r >= 30000) {
                this.r = jCurrentTimeMillis;
                try {
                    nu1 = this.b.e();
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                String str = (String) nu1;
                if (AbstractC2894ag3.b(str, this.n)) {
                    return;
                }
                this.d.k("MEMSEARCH model files ".concat(str == null ? "absent" : "present"));
                C3869eK2 c3869eK3 = this.m;
                if (c3869eK3 != null) {
                    try {
                        FileOutputStream fileOutputStream = c3869eK3.m;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable unused) {
                    }
                    c3869eK3.m = null;
                }
                if (str != null) {
                    try {
                        nu2 = AbstractC4227ff3.g(new File(this.a, "vectors.bin"), str);
                    } catch (Throwable th2) {
                        nu2 = new NU1(th2);
                    }
                    if (nu2 instanceof NU1) {
                        nu2 = null;
                    }
                    c3869eK2 = (C3869eK2) nu2;
                } else {
                    c3869eK2 = null;
                }
                this.m = c3869eK2;
                if (c3869eK2 == null) {
                    str = null;
                }
                this.n = str;
                InterfaceC2799aK2 interfaceC2799aK2 = this.v;
                if (!AbstractC2894ag3.b(interfaceC2799aK2 != null ? interfaceC2799aK2.getTag() : null, this.n)) {
                    o();
                }
                this.o.clear();
                C3869eK2 c3869eK4 = this.m;
                if (c3869eK4 != null) {
                    Iterator it = new HashSet(c3869eK4.k.keySet()).iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        if (!this.k.containsKey(Long.valueOf(jLongValue))) {
                            c3869eK4.e(jLongValue);
                        }
                    }
                    for (C8845wv0 c8845wv0 : this.k.values()) {
                        Integer num = (Integer) c3869eK4.k.get(Long.valueOf(c8845wv0.a));
                        Long lValueOf = num != null ? Long.valueOf(c3869eK4.e[num.intValue()]) : null;
                        long j = c8845wv0.e;
                        if (lValueOf == null || lValueOf.longValue() != j) {
                            this.o.add(Long.valueOf(c8845wv0.a));
                        }
                    }
                }
                f();
                if (!this.o.isEmpty()) {
                    this.B.s(UG2.a);
                }
            }
        }
    }

    public final O12 i() {
        boolean z = (this.v == null || this.n == null) ? false : true;
        int i = this.s;
        return (!z || (i != 0 && ((double) (i - this.t)) / ((double) i) < 0.8d)) ? O12.KEYWORD : O12.HYBRID;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object j(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        C0503Ev0 c0503Ev0;
        C1750Qv0 c1750Qv0;
        C5230jQ1 c5230jQ1;
        C5230jQ1 c5230jQ2;
        C5230jQ1 c5230jQ3;
        if (interfaceC4174fU instanceof C0503Ev0) {
            c0503Ev0 = (C0503Ev0) interfaceC4174fU;
            int i = c0503Ev0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0503Ev0.X = i - Integer.MIN_VALUE;
            } else {
                c0503Ev0 = new C0503Ev0(this, interfaceC4174fU);
            }
        } else {
            c0503Ev0 = new C0503Ev0(this, interfaceC4174fU);
        }
        C0503Ev0 c0503Ev1 = c0503Ev0;
        Object obj = c0503Ev1.V;
        XU xu = XU.O;
        int i2 = c0503Ev1.X;
        if (i2 == 0) {
            Gg3.i(obj);
            C5230jQ1 c5230jQ4 = new C5230jQ1();
            C5230jQ1 c5230jQ5 = new C5230jQ1();
            C5230jQ1 c5230jQ6 = new C5230jQ1();
            QU qu = this.f;
            C0607Fv0 c0607Fv0 = new C0607Fv0(this, interfaceC0035Ai0, c5230jQ6, c5230jQ5, c5230jQ4, null);
            c0503Ev1.R = this;
            c0503Ev1.S = c5230jQ4;
            c0503Ev1.T = c5230jQ5;
            c0503Ev1.U = c5230jQ6;
            c0503Ev1.X = 1;
            if (AbstractC5030if3.h(qu, c0607Fv0, c0503Ev1) == xu) {
                return xu;
            }
            c1750Qv0 = this;
            c5230jQ1 = c5230jQ4;
            c5230jQ2 = c5230jQ5;
            c5230jQ3 = c5230jQ6;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5230jQ3 = c0503Ev1.U;
            c5230jQ2 = c0503Ev1.T;
            c5230jQ1 = c0503Ev1.S;
            c1750Qv0 = c0503Ev1.R;
            Gg3.i(obj);
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = c1750Qv0.d;
        int i3 = c5230jQ3.O;
        int i4 = c5230jQ1.O;
        int i5 = c5230jQ2.O;
        int i6 = c1750Qv0.t;
        StringBuilder sbK = AbstractC1329Mu.k(i3, i4, "MEMSEARCH reconcile n=", " changed=", " removed=");
        sbK.append(i5);
        sbK.append(" pending=");
        sbK.append(i6);
        interfaceC0139Bi0.k(sbK.toString());
        if (c5230jQ1.O + c5230jQ2.O > 0) {
            c1750Qv0.m();
        }
        int i7 = c5230jQ1.O;
        UG2 ug2 = UG2.a;
        if (i7 > 0) {
            c1750Qv0.B.s(ug2);
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(long j, InterfaceC4174fU interfaceC4174fU) {
        C0711Gv0 c0711Gv0;
        C1750Qv0 c1750Qv0;
        if (interfaceC4174fU instanceof C0711Gv0) {
            c0711Gv0 = (C0711Gv0) interfaceC4174fU;
            int i = c0711Gv0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0711Gv0.U = i - Integer.MIN_VALUE;
            } else {
                c0711Gv0 = new C0711Gv0(this, interfaceC4174fU);
            }
        } else {
            c0711Gv0 = new C0711Gv0(this, interfaceC4174fU);
        }
        Object objH = c0711Gv0.S;
        XU xu = XU.O;
        int i2 = c0711Gv0.U;
        if (i2 == 0) {
            Gg3.i(objH);
            C0815Hv0 c0815Hv0 = new C0815Hv0(this, j, null);
            c0711Gv0.R = this;
            c0711Gv0.U = 1;
            objH = AbstractC5030if3.h(this.f, c0815Hv0, c0711Gv0);
            if (objH == xu) {
                return xu;
            }
            c1750Qv0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1750Qv0 = c0711Gv0.R;
            Gg3.i(objH);
        }
        if (((Boolean) objH).booleanValue()) {
            c1750Qv0.m();
        }
        return UG2.a;
    }

    public final void l() {
        C2020Tk2 c2020Tk2;
        synchronized (this.u) {
            try {
                if (this.v == null && ((c2020Tk2 = this.w) == null || !c2020Tk2.c())) {
                    String str = this.n;
                    if (str == null) {
                        return;
                    }
                    if (AbstractC2894ag3.b(this.y, str)) {
                        return;
                    }
                    this.w = AbstractC5030if3.f(this.e, this.f, 0, new C0919Iv0(null, this, str), 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m() {
        synchronized (this.z) {
            C2020Tk2 c2020Tk2 = this.A;
            if (c2020Tk2 == null || !c2020Tk2.c()) {
                this.A = AbstractC5030if3.f(this.e, this.f, 0, new C1023Jv0(this, null), 2);
            }
        }
    }

    public final void n() {
        synchronized (this.u) {
            C2020Tk2 c2020Tk2 = this.x;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            this.x = AbstractC5030if3.f(this.e, this.f, 0, new C1334Mv0(this, null), 2);
        }
    }

    public final void o() {
        InterfaceC2799aK2 interfaceC2799aK2;
        synchronized (this.u) {
            interfaceC2799aK2 = this.v;
            this.v = null;
        }
        if (interfaceC2799aK2 != null) {
            try {
                interfaceC2799aK2.close();
            } catch (Throwable unused) {
            }
            this.d.k("MEMSEARCH model unloaded");
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final Object p(long j, String str, EnumC5024ie1 enumC5024ie1, long j2, InterfaceC4174fU interfaceC4174fU) {
        C1438Nv0 c1438Nv0;
        C1750Qv0 c1750Qv0;
        if (interfaceC4174fU instanceof C1438Nv0) {
            c1438Nv0 = (C1438Nv0) interfaceC4174fU;
            int i = c1438Nv0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1438Nv0.U = i - Integer.MIN_VALUE;
            } else {
                c1438Nv0 = new C1438Nv0(this, interfaceC4174fU);
            }
        } else {
            c1438Nv0 = new C1438Nv0(this, interfaceC4174fU);
        }
        C1438Nv0 c1438Nv1 = c1438Nv0;
        Object objH = c1438Nv1.S;
        XU xu = XU.O;
        int i2 = c1438Nv1.U;
        if (i2 == 0) {
            Gg3.i(objH);
            C1542Ov0 c1542Ov0 = new C1542Ov0(this, j, str, enumC5024ie1, j2, null);
            c1438Nv1.R = this;
            c1438Nv1.U = 1;
            objH = AbstractC5030if3.h(this.f, c1542Ov0, c1438Nv1);
            if (objH == xu) {
                return xu;
            }
            c1750Qv0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1750Qv0 = c1438Nv1.R;
            Gg3.i(objH);
        }
        boolean zBooleanValue = ((Boolean) objH).booleanValue();
        UG2 ug2 = UG2.a;
        if (zBooleanValue) {
            c1750Qv0.m();
            c1750Qv0.B.s(ug2);
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    public final boolean q(long j, String str, EnumC5024ie1 enumC5024ie1, long j2) {
        LinkedHashMap linkedHashMap = this.k;
        C8845wv0 c8845wv0 = (C8845wv0) linkedHashMap.get(Long.valueOf(j));
        if (c8845wv0 != null && AbstractC2894ag3.b(c8845wv0.d, str) && c8845wv0.b == enumC5024ie1 && c8845wv0.c == j2) {
            return false;
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(SD.a));
        long j3 = 0;
        for (int i = 0; i < 8; i++) {
            j3 = (((long) bArrDigest[i]) & 255) | (j3 << 8);
        }
        C2561Yq c2561Yq = this.l;
        if (c8845wv0 == null) {
            linkedHashMap.put(Long.valueOf(j), new C8845wv0(j, enumC5024ie1, j2, str, j3));
            c2561Yq.b(j, QA2.h(str));
        } else {
            if (!AbstractC2894ag3.b(c8845wv0.d, str)) {
                c2561Yq.b(j, QA2.h(str));
            }
            c8845wv0.b = enumC5024ie1;
            c8845wv0.c = j2;
            c8845wv0.d = str;
            c8845wv0.e = j3;
        }
        C3869eK2 c3869eK2 = this.m;
        LinkedHashSet linkedHashSet = this.o;
        if (c3869eK2 == null) {
            linkedHashSet.remove(Long.valueOf(j));
        } else {
            Integer num = (Integer) c3869eK2.k.get(Long.valueOf(j));
            Long lValueOf = num != null ? Long.valueOf(c3869eK2.e[num.intValue()]) : null;
            if (lValueOf != null && lValueOf.longValue() == j3) {
                linkedHashSet.remove(Long.valueOf(j));
            } else {
                linkedHashSet.add(Long.valueOf(j));
            }
        }
        this.p.remove(Long.valueOf(j));
        return true;
    }

    public final void r() {
        C1646Pv0 c1646Pv0 = new C1646Pv0(this, null);
        AbstractC5030if3.f(this.e, this.f, 0, c1646Pv0, 2);
    }
}
