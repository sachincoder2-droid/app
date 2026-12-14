package defpackage;

import android.util.Base64;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: renamed from: Zg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2627Zg1 {
    public static final LinkedHashSet u = B52.g(AbstractC2897ah1.b, B52.i("run_mission", "mission_status", "cancel_mission", "run_agent_task", "cancel_agent_task", "delegate_task", "deep_research", "cancel_research", "post_to_social", "go_to_sleep", "switch_persona", "start_screen_share", "stop_screen_share", "start_commentary", "stop_commentary", "sos_alert", "cancel_sos", "ask_my_pc", "call_my_pc", "duet_call_pc", "end_pc_call", "stop_pc_job", "send_file_to_pc", "answer_call", "reject_call", "end_call", "uninstall_app", "call_speaker", "whatsapp_handle_chat", "whatsapp_stop_handling", "record_macro", "cancel_recording", "play_macro", "huntercode_task", "look_through_camera", "web_fill", "schedule_task", "cancel_scheduled_task", "find_tool", "run_tool"));
    public final WU a;
    public final C6783pC2 b;
    public final C2240Vn2 c;
    public final C4503gh1 d;
    public final InterfaceC0035Ai0 e;
    public final C5746lL1 f;
    public final InterfaceC0139Bi0 g;
    public volatile String h;
    public volatile int j;
    public C2020Tk2 k;
    public volatile C3004b6 l;
    public volatile String m;
    public volatile String p;
    public volatile C6714oy0 q;
    public final String r;
    public Set s;
    public volatile int t = 1;
    public volatile String i = "";
    public volatile String n = "";
    public volatile List o = Q50.O;

    public C2627Zg1(C3639dU c3639dU, C6783pC2 c6783pC2, C2240Vn2 c2240Vn2, C4503gh1 c4503gh1, C2986b21 c2986b21, String str, C5746lL1 c5746lL1, C11 c11) {
        this.a = c3639dU;
        this.b = c6783pC2;
        this.c = c2240Vn2;
        this.d = c4503gh1;
        this.e = c2986b21;
        this.f = c5746lL1;
        this.g = c11;
        this.r = AbstractC8011tn2.o(str) ? "" : AbstractC6079mb1.e("LEARNED SKILLS — the user taught these playbooks. If the task matches one, FOLLOW its steps exactly instead of improvising:\n", str, "\n\n");
        this.s = V50.O;
    }

    public static WD0 c(EnumC4642hD enumC4642hD) {
        int i = enumC4642hD == null ? -1 : AbstractC1275Mg1.a[enumC4642hD.ordinal()];
        WD0 wd0 = WD0.X;
        switch (i) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
            case 10:
            case 11:
            case 12:
            case TYPE_UINT32_VALUE:
                return wd0;
            case 0:
            default:
                throw new C6288nN();
            case 1:
                return WD0.Q;
            case 2:
            case 3:
            case 4:
                return WD0.R;
            case 5:
            case 6:
                return WD0.S;
            case 7:
                return WD0.T;
            case 8:
                return WD0.U;
            case 9:
                return WD0.V;
        }
    }

    public static String h(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((E5) obj).c == 3) {
                arrayList.add(obj);
            }
        }
        String strQ = AbstractC6552oM.Q(arrayList, ", ", null, null, C1371Ne1.T, 30);
        return AbstractC8011tn2.o(strQ) ? "Kuch complete nahi hua tha." : AbstractC6079mb1.e("Yahan tak hua: ", strQ, ".");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x010d A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:63:0x012d  */
    /* JADX WARN: Code duplicated, block: B:64:0x014a  */
    /* JADX WARN: Code duplicated, block: B:67:0x017e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x017f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [PU, fU] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v2, types: [SD0] */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v7, types: [SD0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x017f -> B:69:0x0185). Please report as a decompilation issue!!! */
    public final Object d(String str, String str2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C1379Ng1 c1379Ng1;
        C2627Zg1 c2627Zg1;
        SD0 sd0;
        ?? r1;
        ?? r5;
        C0785Hn2 c0785Hn2;
        C1379Ng1 c1379Ng2;
        C2627Zg1 c2627Zg2;
        int i;
        String str3;
        String str4;
        String str5;
        String str6;
        int i2;
        C0785Hn2 c0785Hn3;
        String str7;
        SD0 sd1;
        ?? r15;
        ?? r6;
        C2627Zg1 c2627Zg3;
        String str8;
        EnumC4642hD enumC4642hD;
        C3004b6 c3004b6;
        C3004b6 c3004b7;
        String str9;
        C2020Tk2 c2020Tk2F;
        if (interfaceC4174fU instanceof C1379Ng1) {
            c1379Ng1 = (C1379Ng1) interfaceC4174fU;
            int i3 = c1379Ng1.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1379Ng1.Y = i3 - Integer.MIN_VALUE;
                c2627Zg1 = this;
            } else {
                c2627Zg1 = this;
                c1379Ng1 = new C1379Ng1(c2627Zg1, interfaceC4174fU);
            }
        } else {
            c2627Zg1 = this;
            c1379Ng1 = new C1379Ng1(c2627Zg1, interfaceC4174fU);
        }
        Object obj = c1379Ng1.W;
        XU xu = XU.O;
        int i4 = c1379Ng1.Y;
        Q50 q50 = Q50.O;
        int i5 = 0;
        int i6 = 1;
        ?? r16 = 0;
        ?? r17 = 0;
        r16 = 0;
        r16 = 0;
        char c = 2;
        try {
            if (i4 == 0) {
                Gg3.i(obj);
                c0785Hn2 = new C0785Hn2(null, "", q50, null, 56);
                c1379Ng2 = c1379Ng1;
                c2627Zg2 = c2627Zg1;
                i = 0;
                str3 = str;
                str4 = str2;
                if (i < 3 || !AbstractC8746wY2.j(c2627Zg2.a)) {
                    return c0785Hn2;
                }
                try {
                    i2 = i + 1;
                    c2020Tk2F = AbstractC5030if3.f(c2627Zg2.a, r16, i5, new C1483Og1(c2627Zg2, r16), 3);
                    if (AbstractC1258Mc0.e(c2627Zg2.t)) {
                        try {
                            C2240Vn2 c2240Vn2 = c2627Zg2.c;
                            c1379Ng2.R = c2627Zg2;
                            c1379Ng2.S = str3;
                            c1379Ng2.T = str4;
                            c1379Ng2.U = c2020Tk2F;
                            c1379Ng2.V = i2;
                            c1379Ng2.Y = i6;
                            Object objF = C2240Vn2.f(c2240Vn2, str3, str4, c1379Ng2);
                            if (objF == xu) {
                                return xu;
                            }
                            str5 = str3;
                            obj = objF;
                            str6 = str4;
                            c1379Ng1 = c1379Ng2;
                            sd0 = c2020Tk2F;
                            r16 = r16;
                            c0785Hn3 = (C0785Hn2) obj;
                            str7 = str6;
                            c = 2;
                            r6 = sd0;
                            r15 = r16;
                            c2627Zg3 = c2627Zg2;
                            str8 = str5;
                            r6.g(r15);
                            if (c0785Hn3.a == null) {
                                return c0785Hn3;
                            }
                            Objects.toString(enumC4642hD);
                            c3004b6 = c2627Zg3.l;
                            if (c3004b6 == null) {
                                c3004b7 = new C3004b6(1, 56, "", null, q50);
                            } else {
                                c3004b7 = c3004b6;
                            }
                            C3004b6 c3004b6A = C3004b6.a(c3004b7, null, 0, "Model busy hai — thoda ruk rahi hoon…", null, null, 55);
                            
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0161: IPUT (r5v11 'c3004b6A' b6), (r7v3 ?? I:??[OBJECT, ARRAY]) Zg1.l b6 in method: Zg1.d(java.lang.String, java.lang.String, fU):java.lang.Object, file: classes.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r7v3 ??
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 407
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.C2627Zg1.d(java.lang.String, java.lang.String, fU):java.lang.Object");
                        }

                        public final String e() {
                            Set setT0;
                            Iterator<String> itKeys;
                            JSONArray jSONArrayOptJSONArray;
                            JSONArray jSONArrayD = C6783pC2.d(this.b.g);
                            HashSet hashSet = new HashSet();
                            StringBuilder sb = new StringBuilder();
                            Map map = AbstractC9361yq0.a;
                            int i = this.t;
                            Set setE = u;
                            if (AbstractC1258Mc0.e(i)) {
                                setE = B52.e(setE, AbstractC9361yq0.b);
                            }
                            int length = jSONArrayD.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayD.optJSONObject(i2);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString = jSONObjectOptJSONObject.optString("name");
                                    if (!AbstractC8011tn2.o(strOptString) && !setE.contains(strOptString)) {
                                        Map map2 = AbstractC9361yq0.a;
                                        if (!AbstractC1258Mc0.e(this.t) || AbstractC9361yq0.c.contains(strOptString)) {
                                            hashSet.add(strOptString);
                                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("parameters");
                                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optJSONObject("properties") : null;
                                            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("parameters");
                                            if (jSONObjectOptJSONObject4 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("required")) == null) {
                                                setT0 = V50.O;
                                            } else {
                                                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                                                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                                                YB0 it = zb0O.iterator();
                                                while (it.Q) {
                                                    arrayList.add(jSONArrayOptJSONArray.optString(it.a()));
                                                }
                                                setT0 = AbstractC6552oM.t0(arrayList);
                                            }
                                            String strI = (jSONObjectOptJSONObject3 == null || (itKeys = jSONObjectOptJSONObject3.keys()) == null) ? "" : Z42.i(Z42.d(itKeys), ", ", new C1587Pg1(jSONObjectOptJSONObject3, setT0, 0), 30);
                                            String strReplace = jSONObjectOptJSONObject.optString("description").replace('\n', ' ');
                                            if (strReplace.length() > 140) {
                                                strReplace = AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(140, strReplace)).toString(), "…");
                                            }
                                            sb.append(strOptString);
                                            sb.append('(');
                                            sb.append(strI);
                                            sb.append(") — ");
                                            sb.append(strReplace);
                                            sb.append('\n');
                                        }
                                    }
                                }
                            }
                            sb.append("sleep(seconds:number) — Pause 3-120s while something slow finishes (image generating, download, page loading). Free: does not use up your tool budget. Always verify afterwards.\nlook_at_screen(question:string) — Take a screenshot of the phone screen and get your question about it answered (e.g. 'Is the generated image fully visible?'). Use to find buttons or CONFIRM visual state when tool results are not enough.\n");
                            hashSet.add("sleep");
                            hashSet.add("look_at_screen");
                            this.s = hashSet;
                            return sb.toString();
                        }

                        public final void f() {
                            C2020Tk2 c2020Tk2 = this.k;
                            if (c2020Tk2 != null) {
                                c2020Tk2.g(null);
                            }
                            this.k = null;
                            String str = this.m;
                            if (str != null) {
                                this.d.d(str, "cancelled", "User ne cancel kiya.");
                            }
                            this.m = null;
                            if (this.l != null) {
                                C3004b6 c3004b6 = this.l;
                                if (c3004b6 == null) {
                                    c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
                                }
                                C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 6, "Cancelled", null, null, 51);
                                this.l = c3004b6A;
                                C6724p01.g0.k(c3004b6A);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                        public final Object g(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
                            C1691Qg1 c1691Qg1;
                            int i;
                            if (interfaceC4174fU instanceof C1691Qg1) {
                                c1691Qg1 = (C1691Qg1) interfaceC4174fU;
                                int i2 = c1691Qg1.U;
                                if ((i2 & Integer.MIN_VALUE) != 0) {
                                    c1691Qg1.U = i2 - Integer.MIN_VALUE;
                                } else {
                                    c1691Qg1 = new C1691Qg1(this, interfaceC4174fU);
                                }
                            } else {
                                c1691Qg1 = new C1691Qg1(this, interfaceC4174fU);
                            }
                            Object obj = c1691Qg1.S;
                            XU xu = XU.O;
                            int i3 = c1691Qg1.U;
                            if (i3 == 0) {
                                Gg3.i(obj);
                                int i4 = AbstractC9316yf3.i(jSONObject.optInt("seconds", 15), 3, 120);
                                C3004b6 c3004b6 = this.l;
                                if (c3004b6 == null) {
                                    c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
                                }
                                C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 0, AbstractC1329Mu.g("Intezaar kar rahi hoon (", i4, "s)…"), null, null, 55);
                                this.l = c3004b6A;
                                MayaForegroundService.T6.i(c3004b6A);
                                File file = AbstractC3806e6.a;
                                AbstractC0094Ax.u("  MISSION SLEEP: ", i4, "s");
                                c1691Qg1.R = i4;
                                c1691Qg1.U = 1;
                                if (R03.b(((long) i4) * 1000, c1691Qg1) == xu) {
                                    return xu;
                                }
                                i = i4;
                            } else {
                                if (i3 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                i = c1691Qg1.R;
                                Gg3.i(obj);
                            }
                            return new JSONObject().put("success", true).put("message", "Slept " + i + "s. Now VERIFY whether the thing actually finished (look_at_screen or a read tool) — if not done yet, sleep again.");
                        }

                        public final void i(String str, WD0 wd0, String str2, Long l) {
                            WD0 wd1 = WD0.O;
                            boolean z = wd0 == wd1;
                            File file = AbstractC3806e6.a;
                            String strName = wd0.name();
                            String strP = AbstractC1258Mc0.p(this.t);
                            int i = this.j;
                            StringBuilder sb = new StringBuilder("MISSION FINISH success=");
                            sb.append(z);
                            sb.append(" end=");
                            sb.append(strName);
                            sb.append(" kind=");
                            NK.i(i, strP, " tools=", ": ", sb);
                            AbstractC0094Ax.y(sb, str2);
                            String str3 = this.n;
                            boolean z2 = wd0 == wd1 || wd0 == WD0.W;
                            boolean z3 = !AbstractC8011tn2.o(this.n);
                            Q50 q50 = Q50.O;
                            if (z3) {
                                if (z2 && this.t == 1) {
                                    try {
                                        C5746lL1 c5746lL1 = this.f;
                                        if (c5746lL1 != null) {
                                            c5746lL1.e(this.n, this.o, z);
                                        }
                                    } catch (Throwable unused) {
                                    }
                                }
                                this.n = "";
                                this.o = q50;
                            }
                            this.d.d(str, z ? "done" : "failed", str2);
                            this.m = null;
                            C3004b6 c3004b6 = this.l;
                            if (c3004b6 == null) {
                                c3004b6 = new C3004b6(1, 56, "", null, q50);
                            }
                            C3004b6 c3004b6A = C3004b6.a(c3004b6, null, z ? 4 : 5, AbstractC5868ln2.p0(120, str2), null, null, 35);
                            this.l = c3004b6A;
                            C6724p01.g0.k(c3004b6A);
                            this.g.k(new C1172Lg1(wd0, str2, this.j, str3, this.t, this.h, l));
                        }

                        public final boolean k() {
                            C2020Tk2 c2020Tk2 = this.k;
                            return c2020Tk2 != null && c2020Tk2.c();
                        }

                        /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
                        /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
                        /* JADX WARN: Code duplicated, block: B:48:0x011a A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:51:0x011f  */
                        /* JADX WARN: Code duplicated, block: B:52:0x0128  */
                        /* JADX WARN: Code duplicated, block: B:55:0x0148 A[RETURN] */
                        /* JADX WARN: Code duplicated, block: B:56:0x0149  */
                        /* JADX WARN: Code duplicated, block: B:59:0x0150  */
                        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                        /* JADX WARN: Instruction removed from duplicated block: B:40:0x00bd, please report this as an issue */
                        public final Object l(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
                            C1795Rg1 c1795Rg1;
                            String str2;
                            byte[] bArr;
                            C2627Zg1 c2627Zg1;
                            String str3;
                            C3004b6 c3004b6;
                            int i;
                            int i2;
                            String strE;
                            int i3;
                            int i4;
                            int i5;
                            String str4;
                            if (interfaceC4174fU instanceof C1795Rg1) {
                                c1795Rg1 = (C1795Rg1) interfaceC4174fU;
                                int i6 = c1795Rg1.Y;
                                if ((i6 & Integer.MIN_VALUE) != 0) {
                                    c1795Rg1.Y = i6 - Integer.MIN_VALUE;
                                } else {
                                    c1795Rg1 = new C1795Rg1(this, interfaceC4174fU);
                                }
                            } else {
                                c1795Rg1 = new C1795Rg1(this, interfaceC4174fU);
                            }
                            Object objN = c1795Rg1.W;
                            XU xu = XU.O;
                            int i7 = c1795Rg1.Y;
                            int i8 = 0;
                            if (i7 == 0) {
                                Gg3.i(objN);
                                str2 = AbstractC8011tn2.o(str) ? "Describe what is on the screen right now." : str;
                                if (!this.c.m()) {
                                    return new JSONObject().put("success", false).put("message", "no vision agent available — decide from tool results instead");
                                }
                                bArr = (byte[]) this.e.a();
                                if (bArr == null) {
                                    C3775e c3775e = C3775e.a;
                                    c1795Rg1.R = this;
                                    c1795Rg1.S = str2;
                                    c1795Rg1.Y = 1;
                                    Object objA = C3775e.a.a(2500L, c1795Rg1);
                                    if (objA == xu) {
                                        return xu;
                                    }
                                    c2627Zg1 = this;
                                    str3 = str2;
                                    objN = objA;
                                } else {
                                    c2627Zg1 = this;
                                }
                                String strEncodeToString = Base64.encodeToString(bArr, 2);
                                c3004b6 = c2627Zg1.l;
                                if (c3004b6 == null) {
                                    c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
                                }
                                C3004b6 c3004b6A = C3004b6.a(c3004b6, null, 0, "Screen dekh rahi hoon…", null, null, 55);
                                c2627Zg1.l = c3004b6A;
                                MayaForegroundService.T6.i(c3004b6A);
                                i = C8711wQ.j;
                                i2 = C8711wQ.k;
                                if (i > 0) {
                                    i8 = 1;
                                }
                                if (i8 != 0) {
                                    strE = AbstractC1329Mu.e(i, i2, " The image is exactly ", "x", " pixels. If you give a position, give it as (x, y) in THAT image's pixels, top-left origin.");
                                } else {
                                    strE = "";
                                }
                                C2240Vn2 c2240Vn2 = c2627Zg1.c;
                                String strH = AbstractC1329Mu.h("You are the eyes of a phone-automation agent. Look at the phone screenshot and answer the agent's question factually in 1-3 short sentences. If the question is a yes/no check, START your answer with YES or NO. Never guess about things that are not visible.", strE);
                                List listSingletonList = Collections.singletonList(strEncodeToString);
                                c1795Rg1.R = null;
                                c1795Rg1.S = null;
                                c1795Rg1.T = i;
                                c1795Rg1.U = i2;
                                c1795Rg1.V = i8;
                                c1795Rg1.Y = 3;
                                objN = c2240Vn2.s(strH, str2, listSingletonList, c1795Rg1);
                                if (objN == xu) {
                                    return xu;
                                }
                                i3 = i;
                                i4 = i8;
                                i5 = i2;
                                str4 = (String) objN;
                                if (str4 != null) {
                                }
                                return new JSONObject().put("success", false).put("message", "vision check failed (rate-limit/net) — try sleep then look again");
                            }
                            if (i7 == 1) {
                                str3 = c1795Rg1.S;
                                c2627Zg1 = c1795Rg1.R;
                                Gg3.i(objN);
                            } else if (i7 == 2) {
                                str3 = c1795Rg1.S;
                                c2627Zg1 = c1795Rg1.R;
                                Gg3.i(objN);
                                String str5 = str3;
                                bArr = (byte[]) objN;
                                str2 = str5;
                                if (bArr == null) {
                                    return new JSONObject().put("success", false).put("message", "no screen frame available — " + C3775e.f() + " — decide from tool results instead");
                                }
                                String strEncodeToString2 = Base64.encodeToString(bArr, 2);
                                c3004b6 = c2627Zg1.l;
                                if (c3004b6 == null) {
                                    c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
                                }
                                C3004b6 c3004b6A2 = C3004b6.a(c3004b6, null, 0, "Screen dekh rahi hoon…", null, null, 55);
                                c2627Zg1.l = c3004b6A2;
                                MayaForegroundService.T6.i(c3004b6A2);
                                i = C8711wQ.j;
                                i2 = C8711wQ.k;
                                if (i > 0 && i2 > 0) {
                                    i8 = 1;
                                }
                                if (i8 != 0) {
                                    strE = AbstractC1329Mu.e(i, i2, " The image is exactly ", "x", " pixels. If you give a position, give it as (x, y) in THAT image's pixels, top-left origin.");
                                } else {
                                    strE = "";
                                }
                                C2240Vn2 c2240Vn3 = c2627Zg1.c;
                                String strH2 = AbstractC1329Mu.h("You are the eyes of a phone-automation agent. Look at the phone screenshot and answer the agent's question factually in 1-3 short sentences. If the question is a yes/no check, START your answer with YES or NO. Never guess about things that are not visible.", strE);
                                List listSingletonList2 = Collections.singletonList(strEncodeToString2);
                                c1795Rg1.R = null;
                                c1795Rg1.S = null;
                                c1795Rg1.T = i;
                                c1795Rg1.U = i2;
                                c1795Rg1.V = i8;
                                c1795Rg1.Y = 3;
                                objN = c2240Vn3.s(strH2, str2, listSingletonList2, c1795Rg1);
                                if (objN == xu) {
                                    return xu;
                                }
                                i3 = i;
                                i4 = i8;
                                i5 = i2;
                            } else {
                                if (i7 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                i4 = c1795Rg1.V;
                                i5 = c1795Rg1.U;
                                i3 = c1795Rg1.T;
                                Gg3.i(objN);
                            }
                            str4 = (String) objN;
                            if (str4 != null || AbstractC8011tn2.o(str4)) {
                                return new JSONObject().put("success", false).put("message", "vision check failed (rate-limit/net) — try sleep then look again");
                            }
                            String strE2 = i4 != 0 ? AbstractC1329Mu.e(i3, i5, " [Any (x, y) above is in IMAGE space, ", "x", ". To tap it you MUST call tap_coordinates with space='image' — passing it raw taps the wrong place.]") : "";
                            return new JSONObject().put("success", true).put("message", "SCREEN: " + AbstractC5868ln2.s0(str4).toString() + strE2);
                            MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objN;
                            if (mayaAccessibilityService != null) {
                                c1795Rg1.R = c2627Zg1;
                                c1795Rg1.S = str3;
                                c1795Rg1.Y = 2;
                                objN = MayaAccessibilityService.N(mayaAccessibilityService, c1795Rg1);
                                if (objN == xu) {
                                    return xu;
                                }
                                String str6 = str3;
                                bArr = (byte[]) objN;
                                str2 = str6;
                            } else {
                                str2 = str3;
                                bArr = null;
                            }
                            if (bArr == null) {
                                return new JSONObject().put("success", false).put("message", "no screen frame available — " + C3775e.f() + " — decide from tool results instead");
                            }
                            String strEncodeToString3 = Base64.encodeToString(bArr, 2);
                            c3004b6 = c2627Zg1.l;
                            if (c3004b6 == null) {
                                c3004b6 = new C3004b6(1, 56, "", null, Q50.O);
                            }
                            C3004b6 c3004b6A3 = C3004b6.a(c3004b6, null, 0, "Screen dekh rahi hoon…", null, null, 55);
                            c2627Zg1.l = c3004b6A3;
                            MayaForegroundService.T6.i(c3004b6A3);
                            i = C8711wQ.j;
                            i2 = C8711wQ.k;
                            if (i > 0) {
                                i8 = 1;
                            }
                            if (i8 != 0) {
                                strE = AbstractC1329Mu.e(i, i2, " The image is exactly ", "x", " pixels. If you give a position, give it as (x, y) in THAT image's pixels, top-left origin.");
                            } else {
                                strE = "";
                            }
                            C2240Vn2 c2240Vn4 = c2627Zg1.c;
                            String strH3 = AbstractC1329Mu.h("You are the eyes of a phone-automation agent. Look at the phone screenshot and answer the agent's question factually in 1-3 short sentences. If the question is a yes/no check, START your answer with YES or NO. Never guess about things that are not visible.", strE);
                            List listSingletonList3 = Collections.singletonList(strEncodeToString3);
                            c1795Rg1.R = null;
                            c1795Rg1.S = null;
                            c1795Rg1.T = i;
                            c1795Rg1.U = i2;
                            c1795Rg1.V = i8;
                            c1795Rg1.Y = 3;
                            objN = c2240Vn4.s(strH3, str2, listSingletonList3, c1795Rg1);
                            if (objN == xu) {
                                return xu;
                            }
                            i3 = i;
                            i4 = i8;
                            i5 = i2;
                            str4 = (String) objN;
                            if (str4 != null) {
                            }
                            return new JSONObject().put("success", false).put("message", "vision check failed (rate-limit/net) — try sleep then look again");
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        public final Object m(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
                            C1899Sg1 c1899Sg1;
                            C4408gL1 c4408gL1D;
                            if (interfaceC4174fU instanceof C1899Sg1) {
                                c1899Sg1 = (C1899Sg1) interfaceC4174fU;
                                int i = c1899Sg1.T;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    c1899Sg1.T = i - Integer.MIN_VALUE;
                                } else {
                                    c1899Sg1 = new C1899Sg1(this, interfaceC4174fU);
                                }
                            } else {
                                c1899Sg1 = new C1899Sg1(this, interfaceC4174fU);
                            }
                            Object objQ = c1899Sg1.R;
                            XU xu = XU.O;
                            int i2 = c1899Sg1.T;
                            if (i2 == 0) {
                                Gg3.i(objQ);
                                String strE = null;
                                C5746lL1 c5746lL1 = this.f;
                                if (c5746lL1 != null && (c4408gL1D = c5746lL1.d(str)) != null) {
                                    if (c4408gL1D.a() != 3 || !(!c4408gL1D.d.isEmpty())) {
                                        c4408gL1D = null;
                                    }
                                    if (c4408gL1D != null) {
                                        strE = AbstractC6079mb1.e("PREVIOUSLY this kind of task was done as follows, but it has failed recently - treat it as a hint, verify each step, and change what no longer fits:\n", AbstractC6552oM.Q(c4408gL1D.d, "\n", null, null, C1371Ne1.U, 30), "\n\n");
                                    }
                                }
                                if (strE == null) {
                                    strE = "";
                                }
                                String strI = AbstractC1329Mu.i(this.r, strE, "You break a phone-assistant task into 2-8 ordered steps, each achievable with ONE tool call from the catalog. Keep steps short and imperative, in the task's own language. Output ONLY a JSON array of strings — no numbering, no prose, no markdown.", new StringBuilder());
                                String strJ = AbstractC1258Mc0.j("TASK: ", str, "\n\nTOOL CATALOG:\n", str2);
                                c1899Sg1.T = 1;
                                objQ = C2240Vn2.q(this.c, strI, strJ, c1899Sg1);
                                if (objQ == xu) {
                                    return xu;
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Gg3.i(objQ);
                            }
                            String str3 = (String) objQ;
                            if (str3 == null) {
                                return Q50.O;
                            }
                            List listF = B52.f(str3);
                            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listF, 10));
                            Iterator it = listF.iterator();
                            while (it.hasNext()) {
                                AbstractC0094Ax.w((String) it.next(), arrayList);
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : arrayList) {
                                if (((String) obj).length() > 0) {
                                    arrayList2.add(obj);
                                }
                            }
                            return AbstractC6552oM.l0(arrayList2, 8);
                        }

                        /* JADX WARN: Code duplicated, block: B:103:0x04d6  */
                        /* JADX WARN: Code duplicated, block: B:105:0x04df  */
                        /* JADX WARN: Code duplicated, block: B:109:0x04e9  */
                        /* JADX WARN: Code duplicated, block: B:112:0x0525  */
                        /* JADX WARN: Code duplicated, block: B:114:0x0566  */
                        /* JADX WARN: Code duplicated, block: B:117:0x058a  */
                        /* JADX WARN: Code duplicated, block: B:118:0x059c  */
                        /* JADX WARN: Code duplicated, block: B:121:0x05b4  */
                        /* JADX WARN: Code duplicated, block: B:123:0x05be  */
                        /* JADX WARN: Code duplicated, block: B:125:0x05d0  */
                        /* JADX WARN: Code duplicated, block: B:126:0x05d3  */
                        /* JADX WARN: Code duplicated, block: B:129:0x05e7  */
                        /* JADX WARN: Code duplicated, block: B:131:0x05ec  */
                        /* JADX WARN: Code duplicated, block: B:138:0x06c4  */
                        /* JADX WARN: Code duplicated, block: B:141:0x0727 A[RETURN] */
                        /* JADX WARN: Code duplicated, block: B:142:0x0728  */
                        /* JADX WARN: Code duplicated, block: B:156:0x07ac  */
                        /* JADX WARN: Code duplicated, block: B:158:0x07b3  */
                        /* JADX WARN: Code duplicated, block: B:160:0x07bb  */
                        /* JADX WARN: Code duplicated, block: B:162:0x07d0 A[ADDED_TO_REGION] */
                        /* JADX WARN: Code duplicated, block: B:166:0x07e2  */
                        /* JADX WARN: Code duplicated, block: B:168:0x080a  */
                        /* JADX WARN: Code duplicated, block: B:170:0x082d  */
                        /* JADX WARN: Code duplicated, block: B:171:0x084b  */
                        /* JADX WARN: Code duplicated, block: B:173:0x0870  */
                        /* JADX WARN: Code duplicated, block: B:175:0x0883 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:176:0x0885  */
                        /* JADX WARN: Code duplicated, block: B:177:0x0888  */
                        /* JADX WARN: Code duplicated, block: B:179:0x088c  */
                        /* JADX WARN: Code duplicated, block: B:182:0x08a5 A[LOOP:0: B:180:0x089f->B:182:0x08a5, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:186:0x08bd  */
                        /* JADX WARN: Code duplicated, block: B:189:0x08ee  */
                        /* JADX WARN: Code duplicated, block: B:190:0x08f1  */
                        /* JADX WARN: Code duplicated, block: B:192:0x08fa  */
                        /* JADX WARN: Code duplicated, block: B:193:0x08fd  */
                        /* JADX WARN: Code duplicated, block: B:196:0x0906  */
                        /* JADX WARN: Code duplicated, block: B:198:0x0910  */
                        /* JADX WARN: Code duplicated, block: B:200:0x0918  */
                        /* JADX WARN: Code duplicated, block: B:203:0x093b A[LOOP:1: B:201:0x0932->B:203:0x093b, LOOP_END] */
                        /* JADX WARN: Code duplicated, block: B:207:0x0959  */
                        /* JADX WARN: Code duplicated, block: B:211:0x096e  */
                        /* JADX WARN: Code duplicated, block: B:213:0x0974  */
                        /* JADX WARN: Code duplicated, block: B:216:0x097e  */
                        /* JADX WARN: Code duplicated, block: B:218:0x0981  */
                        /* JADX WARN: Code duplicated, block: B:254:0x0a85  */
                        /* JADX WARN: Code duplicated, block: B:255:0x0a88  */
                        /* JADX WARN: Code duplicated, block: B:257:0x0a94  */
                        /* JADX WARN: Code duplicated, block: B:259:0x0aa9  */
                        /* JADX WARN: Code duplicated, block: B:262:0x0ab4  */
                        /* JADX WARN: Code duplicated, block: B:264:0x0ac3  */
                        /* JADX WARN: Code duplicated, block: B:267:0x0ad1  */
                        /* JADX WARN: Code duplicated, block: B:269:0x0ad9  */
                        /* JADX WARN: Code duplicated, block: B:371:0x0f3d  */
                        /* JADX WARN: Code duplicated, block: B:373:0x0f44  */
                        /* JADX WARN: Code duplicated, block: B:376:0x0f82  */
                        /* JADX WARN: Code duplicated, block: B:378:0x0fac  */
                        /* JADX WARN: Code duplicated, block: B:380:0x0fb0  */
                        /* JADX WARN: Code duplicated, block: B:381:0x0fb3  */
                        /* JADX WARN: Code duplicated, block: B:384:0x1008 A[RETURN] */
                        /* JADX WARN: Code duplicated, block: B:385:0x1009  */
                        /* JADX WARN: Code duplicated, block: B:400:0x0968 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:403:0x0953 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:420:0x0630 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
                        /* JADX WARN: Code duplicated, block: B:97:0x04bc  */
                        /* JADX WARN: Code duplicated, block: B:99:0x04c6  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r47v13 */
                        /* JADX WARN: Type inference failed for: r47v14 */
                        /* JADX WARN: Type inference failed for: r47v15 */
                        /* JADX WARN: Type inference failed for: r47v16 */
                        /* JADX WARN: Type inference failed for: r6v0, types: [int] */
                        /* JADX WARN: Type inference failed for: r6v1, types: [Zg1] */
                        /* JADX WARN: Type inference failed for: r6v11 */
                        /* JADX WARN: Type inference failed for: r6v15 */
                        /* JADX WARN: Type inference failed for: r6v22 */
                        /* JADX WARN: Type inference failed for: r6v23 */
                        /* JADX WARN: Type inference failed for: r6v24 */
                        /* JADX WARN: Type inference failed for: r6v25, types: [Zg1] */
                        /* JADX WARN: Type inference failed for: r6v26, types: [Zg1, java.lang.Object] */
                        /* JADX WARN: Type inference failed for: r6v27, types: [Zg1] */
                        /* JADX WARN: Type inference failed for: r6v28 */
                        /* JADX WARN: Type inference failed for: r6v33 */
                        /* JADX WARN: Type inference failed for: r6v43 */
                        /* JADX WARN: Type inference failed for: r6v46 */
                        /* JADX WARN: Type inference failed for: r6v48 */
                        /* JADX WARN: Type inference failed for: r6v49 */
                        /* JADX WARN: Type inference failed for: r6v50 */
                        /* JADX WARN: Type inference failed for: r6v51 */
                        /* JADX WARN: Type inference failed for: r6v52 */
                        /* JADX WARN: Type inference failed for: r6v53 */
                        /* JADX WARN: Type inference failed for: r6v54 */
                        /* JADX WARN: Type inference failed for: r6v55 */
                        /* JADX WARN: Type inference failed for: r6v56 */
                        /* JADX WARN: Type inference failed for: r6v57 */
                        /* JADX WARN: Type inference failed for: r6v58 */
                        /* JADX WARN: Type inference failed for: r6v59 */
                        /* JADX WARN: Type inference failed for: r6v60 */
                        /* JADX WARN: Type inference failed for: r7v68, types: [Zg1] */
                        /* JADX WARN: Type inference failed for: r7v76, types: [Zg1] */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:170:0x082d -> B:96:0x04ba). Please report as a decompilation issue!!! */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:278:0x0b2a -> B:96:0x04ba). Please report as a decompilation issue!!! */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:385:0x1009 -> B:386:0x1019). Please report as a decompilation issue!!! */
                        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                            */
                        public final java.lang.Object n(java.lang.String r64, defpackage.InterfaceC4174fU r65) {
                            /*
                                Method dump skipped, instruction units count: 4274
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: defpackage.C2627Zg1.n(java.lang.String, fU):java.lang.Object");
                        }

                        public final long o(String str, JSONObject jSONObject) throws JSONException {
                            if (!AbstractC2894ag3.b(str, "termux_run") || !AbstractC1258Mc0.e(this.t)) {
                                return 90000L;
                            }
                            double dOptDouble = jSONObject.optDouble("timeout_sec", 30.0d);
                            long j = AbstractC9316yf3.j((long) (Double.isNaN(dOptDouble) ? 30.0d : dOptDouble), 30L, 600L);
                            jSONObject.put("timeout_sec", j);
                            return (j + 30) * 1000;
                        }
                    }
