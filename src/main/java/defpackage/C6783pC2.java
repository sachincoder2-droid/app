package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: pC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6783pC2 {
    public static final List n;
    public static final C3208br2 o;
    public static final Set p;
    public static final Set q;
    public static final ArrayList r;
    public final InterfaceC0139Bi0 a;
    public final InterfaceC0139Bi0 b;
    public final InterfaceC0139Bi0 c;
    public final InterfaceC0035Ai0 d;
    public final InterfaceC0139Bi0 e;
    public final InterfaceC0139Bi0 f;
    public final ArrayList g;
    public final C3208br2 j;
    public volatile InterfaceC0035Ai0 h = C8823wp2.b0;
    public volatile Set i = V50.O;
    public final C3208br2 k = new C3208br2(new C6247nC2(this, 0));
    public final C3208br2 l = new C3208br2(new C6247nC2(this, 1));
    public final CQ1 m = new CQ1(3);

    static {
        List listI = AbstractC6820pM.i("find_tool", "run_tool");
        n = listI;
        o = new C3208br2(C8823wp2.a0);
        p = B52.i("nearby_send", "post_photo_to_social", "publish_content", "send_lead_message", "tap_text", "tap_element", "tap_coordinates", "swipe_screen", "scroll_screen", "scroll_to", "go_home", "go_back", "open_recents", "open_app_by_name", "browser_search", "read_screen_elements", "wait_for_screen_text", "type_text", "fill_form", "press_keys", "settings_toggle", "take_screenshot", "read_screen_text", "whatsapp_send_message", "whatsapp_send_to_number", "whatsapp_read_chat", "whatsapp_call", "whatsapp_send_file", "whatsapp_send_voice_note", "whatsapp_delete_message", "youtube_search_and_play", "youtube", "instagram", "facebook", "web_open", "web_read", "web_fill", "web_click", "web_submit", "instagram_reels", "save_script_to_notes", "send_report");
        q = B52.i("send_sms", "send_email", "send_webhook", "nearby_send", "add_holding", "remove_holding", "add_reminder", "add_calendar_event", "save_contact", "schedule_task", "todoist_add_task", "todoist_complete_task", "notion_create_page", "notion_append_text", "telegram_send_message", "telegram_send_file", "github_create_issue", "github_create_pr", "gitlab_create_issue", "gitlab_write_file", "linear_create_issue", "drive_upload_file", "drive_share_link", "deep_research", "deploy_website", "unpublish_website", "publish_to_github", "set_git_identity", "create_website", "create_code_project", "create_document", "create_skill", "update_document", "run_mission", "post_to_social", "post_photo_to_social", "media_play_pause", "media_next", "media_previous", "look_through_camera", "whose_face", "enroll_face", "share_photo_with_everyone_in_it", "take_selfie", "smart_home_control", "web_click", "web_submit", "chess_start", "chess_move", "chess_undo", "chess_resign", "chess_lesson", "chess_analyze", "play_move_for_me", "play_invite", "play_answer_invite", "play_message", "play_find_match", "snakes_start", "snakes_roll", "snakes_quit", "ludo_start", "ludo_roll", "ludo_move", "ludo_play_for_me", "ludo_quit", "carrom_start", "carrom_play_for_me", "carrom_resign", "youtube", "press_keys", "instagram", "facebook", "ask_my_pc", "stop_pc_job", "send_file_to_pc");
        List list = FB2.a;
        int size = 80 - listI.size();
        if (size < 0) {
            size = 0;
        }
        List listL0 = AbstractC6552oM.l0(FB2.a(), size);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listL0, 10));
        Iterator it = listL0.iterator();
        while (it.hasNext()) {
            arrayList.add(((EB2) it.next()).a);
        }
        r = arrayList;
    }

    public C6783pC2(List list, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0139Bi0 interfaceC0139Bi2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi3, InterfaceC0139Bi0 interfaceC0139Bi4) {
        this.a = interfaceC0139Bi0;
        this.b = interfaceC0139Bi1;
        this.c = interfaceC0139Bi2;
        this.d = interfaceC0035Ai0;
        this.e = interfaceC0139Bi3;
        this.f = interfaceC0139Bi4;
        this.g = AbstractC6552oM.d0(new ND2(new C6247nC2(this, 2), new C6247nC2(this, 3), new C6247nC2(this, 4)), list);
        this.j = new C3208br2(new C7038q92(16, this, list));
    }

    public static final void a(JSONObject jSONObject, C5766lQ1 c5766lQ1, String str, String str2, String str3, String str4) throws JSONException {
        jSONObject.put(str3, jSONObject.get(str2));
        jSONObject.remove(str2);
        ((List) c5766lQ1.O).remove(str2);
        File file = AbstractC3806e6.a;
        StringBuilder sbN = AbstractC0094Ax.n("  run_tool: '", str2, "' adopted as '", str3, "' for ");
        sbN.append(str);
        sbN.append(" (");
        sbN.append(str4);
        sbN.append(")");
        AbstractC3806e6.c(sbN.toString());
    }

    public static final ArrayList b(ArrayList arrayList, JSONObject jSONObject) {
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (AbstractC8011tn2.o(jSONObject.optString((String) obj))) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static JSONArray d(List list) {
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = new JSONArray();
        ArrayList<JSONObject> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC8159uM.u(((InterfaceC3035bC2) it.next()).c(), arrayList);
        }
        for (JSONObject jSONObject : arrayList) {
            String strOptString = jSONObject.optString("name");
            if (jSONObject.has("_missing")) {
                File file = AbstractC3806e6.a;
                PU1.f("TOOLS not in bundle: ", strOptString);
            } else if (strOptString.length() > 0 && hashSet.add(strOptString)) {
                jSONArray.put(jSONObject);
            } else if (strOptString.length() > 0) {
                File file2 = AbstractC3806e6.a;
                AbstractC0094Ax.v("TOOL DUPLICATE NAME '", strOptString, "' — later suite's version is unreachable");
            }
        }
        return jSONArray;
    }

    public final JSONObject c(String str) {
        JSONArray jSONArrayD = d(this.g);
        int length = jSONArrayD.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayD.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && AbstractC2894ag3.b(jSONObjectOptJSONObject.optString("name"), str)) {
                return jSONObjectOptJSONObject;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0283 A[Catch: all -> 0x02ba, TryCatch #4 {, blocks: (B:99:0x027d, B:101:0x0283, B:104:0x028c, B:105:0x02a6, B:107:0x02b0), top: B:197:0x027d }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02bf A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:116:0x02c8 A[Catch: Exception -> 0x031f, TRY_LEAVE, TryCatch #1 {Exception -> 0x031f, blocks: (B:114:0x02c0, B:116:0x02c8), top: B:192:0x02c0 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:124:0x02fe A[Catch: Exception -> 0x031a, TryCatch #3 {Exception -> 0x031a, blocks: (B:122:0x02f6, B:124:0x02fe, B:118:0x02dd, B:130:0x0323), top: B:196:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0323 A[Catch: Exception -> 0x031a, TRY_LEAVE, TryCatch #3 {Exception -> 0x031a, blocks: (B:122:0x02f6, B:124:0x02fe, B:118:0x02dd, B:130:0x0323), top: B:196:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0336 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:133:0x0337  */
    /* JADX WARN: Code duplicated, block: B:140:0x0369  */
    /* JADX WARN: Code duplicated, block: B:142:0x037f  */
    /* JADX WARN: Code duplicated, block: B:143:0x0386  */
    /* JADX WARN: Code duplicated, block: B:145:0x0390  */
    /* JADX WARN: Code duplicated, block: B:148:0x039a A[LOOP:1: B:144:0x038e->B:148:0x039a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:152:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:157:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:159:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:161:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:169:0x0411  */
    /* JADX WARN: Code duplicated, block: B:170:0x0413  */
    /* JADX WARN: Code duplicated, block: B:172:0x041c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0435  */
    /* JADX WARN: Code duplicated, block: B:181:0x0451  */
    /* JADX WARN: Code duplicated, block: B:182:0x0457  */
    /* JADX WARN: Code duplicated, block: B:185:0x0475  */
    /* JADX WARN: Code duplicated, block: B:187:0x047b  */
    /* JADX WARN: Code duplicated, block: B:197:0x027d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x039c A[EDGE_INSN: B:204:0x039c->B:149:0x039c BREAK  A[LOOP:1: B:144:0x038e->B:148:0x039a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0173  */
    /* JADX WARN: Code duplicated, block: B:56:0x0177  */
    /* JADX WARN: Code duplicated, block: B:59:0x019a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x019b  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0218 A[LOOP:3: B:79:0x0212->B:81:0x0218, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x022a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0233  */
    /* JADX WARN: Code duplicated, block: B:88:0x0252  */
    /* JADX WARN: Code duplicated, block: B:97:0x0271  */
    /* JADX WARN: Instruction removed from duplicated block: B:124:0x02fe, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x0386, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [Bi0] */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v38, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v48, types: [Bi0] */
    /* JADX WARN: Type inference failed for: r0v57, types: [kC2] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v30, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v38, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v36, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v48, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r5v32, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v12, types: [bC2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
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
    public final Object e(String str, JSONObject jSONObject, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C6515oC2 c6515oC2;
        ?? r3;
        StackTraceElement[] stackTrace;
        ArrayList arrayList;
        int i;
        int i2;
        List listQ;
        JSONObject jSONObjectR;
        String message;
        int iL;
        int iL2;
        int i3;
        int iL3;
        String string;
        int length;
        int i4;
        char cCharAt;
        long jElapsedRealtime;
        String str2;
        JSONObject jSONObject2;
        C6783pC2 c6783pC2;
        String str3;
        boolean z2;
        boolean zBooleanValue;
        String str4;
        C6783pC2 c6783pC3;
        boolean zBooleanValue2;
        boolean z3;
        JSONObject jSONObject3;
        String str5;
        boolean z4;
        String str6;
        C7854tC2 c7854tC2;
        Object objK;
        C7854tC2 c7854tC3;
        int i5;
        Iterator it;
        Object next;
        ?? r7;
        C7051qC2 c7051qC2;
        int i6;
        int i7;
        C6783pC2 c6783pC4;
        ?? r0;
        boolean zIsEmpty;
        List listE;
        ArrayList arrayList2;
        Iterator it2;
        String strF;
        boolean z5;
        ?? r2;
        ?? r4 = 1;
        if (interfaceC4174fU instanceof C6515oC2) {
            c6515oC2 = (C6515oC2) interfaceC4174fU;
            int i8 = c6515oC2.b0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c6515oC2.b0 = i8 - Integer.MIN_VALUE;
            } else {
                c6515oC2 = new C6515oC2(this, interfaceC4174fU);
            }
        } else {
            c6515oC2 = new C6515oC2(this, interfaceC4174fU);
        }
        Object objB = c6515oC2.Z;
        XU xu = XU.O;
        int i9 = c6515oC2.b0;
        String strSubstring = null;
        try {
            if (i9 == 0) {
                Gg3.i(objB);
                C5911ly1 c5911ly1G = g(str, jSONObject);
                String str7 = (String) c5911ly1G.O;
                JSONObject jSONObject4 = (JSONObject) c5911ly1G.P;
                if (AbstractC2894ag3.b(str7, "run_tool")) {
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("run_tool NO TARGET — keys=[" + Z42.i(Z42.d(jSONObject4.keys()), ",", null, 62) + "]");
                    JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC7956tb3.w(jSONObject4), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR2.put("_reason", "needs_input");
                    }
                    return jSONObjectR2;
                }
                jElapsedRealtime = SystemClock.elapsedRealtime();
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.a;
                c6515oC2.R = this;
                c6515oC2.S = str;
                c6515oC2.T = str7;
                c6515oC2.U = jSONObject4;
                c6515oC2.V = z;
                c6515oC2.X = jElapsedRealtime;
                c6515oC2.b0 = 1;
                Object objK2 = interfaceC0139Bi0.k(c6515oC2);
                if (objK2 == xu) {
                    return xu;
                }
                str2 = str;
                jSONObject2 = jSONObject4;
                objB = objK2;
                c6783pC2 = this;
                str3 = str7;
                z2 = z;
            } else if (i9 == 1) {
                jElapsedRealtime = c6515oC2.X;
                z2 = c6515oC2.V;
                jSONObject2 = c6515oC2.U;
                str3 = c6515oC2.T;
                str2 = c6515oC2.S;
                c6783pC2 = (C6783pC2) c6515oC2.R;
                Gg3.i(objB);
            } else {
                if (i9 != 2) {
                    if (i9 == 3) {
                        i5 = c6515oC2.Y;
                        c7854tC3 = (C7854tC2) c6515oC2.R;
                        Gg3.i(objB);
                        if (i5 != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        c7854tC3.getClass();
                        return C7854tC2.b((String) objB, "unlicensed", z5);
                    }
                    if (i9 == 4) {
                        i7 = c6515oC2.Y;
                        String str8 = c6515oC2.S;
                        c6783pC4 = (C6783pC2) c6515oC2.R;
                        try {
                            Gg3.i(objB);
                            r2 = str8;
                            jSONObjectR = (JSONObject) objB;
                            if (c6783pC4.m.d != i7) {
                                File file2 = AbstractC3806e6.a;
                                AbstractC3806e6.c("TOOL " + r2 + " REFIRE — answered from the first call");
                            }
                            r3 = r2;
                            AtomicInteger atomicInteger = AbstractC5733lI0.a;
                            AbstractC5733lI0.c("t7", "tool-done name=" + r3 + " ok=" + jSONObjectR.optBoolean("success"));
                        } catch (Exception e) {
                            e = e;
                            r3 = str8;
                            if (e instanceof CancellationException) {
                                throw e;
                            }
                            File file3 = AbstractC3806e6.a;
                            String name = e.getClass().getName();
                            String message2 = e.getMessage();
                            stackTrace = e.getStackTrace();
                            if (3 >= stackTrace.length) {
                                listQ = AbstractC0450Ei.Q(stackTrace);
                            } else {
                                arrayList = new ArrayList(3);
                                i2 = 0;
                                for (StackTraceElement stackTraceElement : stackTrace) {
                                    arrayList.add(stackTraceElement);
                                    i2++;
                                    if (i2 == 3) {
                                        break;
                                        break;
                                    }
                                }
                                listQ = arrayList;
                            }
                            String strQ = AbstractC6552oM.Q(listQ, " | ", null, null, null, 62);
                            StringBuilder sbN = AbstractC0094Ax.n("TOOL ", r3, " THREW ", name, ": ");
                            sbN.append(message2);
                            sbN.append(" @ ");
                            sbN.append(strQ);
                            AbstractC3806e6.c(sbN.toString());
                            if (e instanceof JSONException) {
                                iL = AbstractC5868ln2.L(message, "No value for ", 0, false, 6);
                                if (iL >= 0) {
                                    string = AbstractC5868ln2.s0(message.substring(iL + 13)).toString();
                                    length = string.length();
                                    while (i4 < length) {
                                        cCharAt = string.charAt(i4);
                                        if (Character.isLetterOrDigit(cCharAt)) {
                                        }
                                    }
                                    if (string.length() != 0) {
                                        strSubstring = string;
                                    }
                                } else {
                                    iL2 = AbstractC5868ln2.L(message, "[\"", 0, false, 6);
                                    if (iL2 >= 0) {
                                        strSubstring = message.substring(i3, iL3);
                                    }
                                }
                            }
                            if (strSubstring != null) {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", r3, "' chalane ke liye '", strSubstring, "' chahiye, jo call me nahi aaya. User se poochho ya sahi value ke saath dobara bhejo."), false);
                                if (!AbstractC8011tn2.o("needs_input")) {
                                    jSONObjectR.put("_reason", "needs_input");
                                }
                            } else {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Error in ", r3, ": ", e.getMessage()), false);
                                if (!AbstractC8011tn2.o("error")) {
                                    jSONObjectR.put("_reason", "error");
                                }
                            }
                        }
                        return jSONObjectR;
                    }
                    if (i9 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3 = (String) c6515oC2.R;
                    try {
                        Gg3.i(objB);
                        r3 = r3;
                        try {
                            jSONObjectR = (JSONObject) objB;
                            r3 = r3;
                            AtomicInteger atomicInteger2 = AbstractC5733lI0.a;
                            AbstractC5733lI0.c("t7", "tool-done name=" + r3 + " ok=" + jSONObjectR.optBoolean("success"));
                        } catch (Exception e2) {
                            e = e2;
                            if (e instanceof CancellationException) {
                                throw e;
                            }
                            File file4 = AbstractC3806e6.a;
                            String name2 = e.getClass().getName();
                            String message3 = e.getMessage();
                            stackTrace = e.getStackTrace();
                            if (3 >= stackTrace.length) {
                                listQ = AbstractC0450Ei.Q(stackTrace);
                            } else {
                                arrayList = new ArrayList(3);
                                i2 = 0;
                                while (i < r8) {
                                    arrayList.add(stackTraceElement);
                                    i2++;
                                    if (i2 == 3) {
                                        break;
                                    }
                                }
                                listQ = arrayList;
                            }
                            String strQ2 = AbstractC6552oM.Q(listQ, " | ", null, null, null, 62);
                            StringBuilder sbN2 = AbstractC0094Ax.n("TOOL ", r3, " THREW ", name2, ": ");
                            sbN2.append(message3);
                            sbN2.append(" @ ");
                            sbN2.append(strQ2);
                            AbstractC3806e6.c(sbN2.toString());
                            if (e instanceof JSONException) {
                                iL = AbstractC5868ln2.L(message, "No value for ", 0, false, 6);
                                if (iL >= 0) {
                                    string = AbstractC5868ln2.s0(message.substring(iL + 13)).toString();
                                    length = string.length();
                                    while (i4 < length) {
                                        cCharAt = string.charAt(i4);
                                        if (Character.isLetterOrDigit(cCharAt)) {
                                        }
                                    }
                                    if (string.length() != 0) {
                                        strSubstring = string;
                                    }
                                } else {
                                    iL2 = AbstractC5868ln2.L(message, "[\"", 0, false, 6);
                                    if (iL2 >= 0) {
                                        strSubstring = message.substring(i3, iL3);
                                    }
                                }
                            }
                            if (strSubstring != null) {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", r3, "' chalane ke liye '", strSubstring, "' chahiye, jo call me nahi aaya. User se poochho ya sahi value ke saath dobara bhejo."), false);
                                if (!AbstractC8011tn2.o("needs_input")) {
                                    jSONObjectR.put("_reason", "needs_input");
                                }
                            } else {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Error in ", r3, ": ", e.getMessage()), false);
                                if (!AbstractC8011tn2.o("error")) {
                                    jSONObjectR.put("_reason", "error");
                                }
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        if (e instanceof CancellationException) {
                            throw e;
                        }
                        File file5 = AbstractC3806e6.a;
                        String name3 = e.getClass().getName();
                        String message4 = e.getMessage();
                        stackTrace = e.getStackTrace();
                        if (3 >= stackTrace.length) {
                            listQ = AbstractC0450Ei.Q(stackTrace);
                        } else {
                            arrayList = new ArrayList(3);
                            i2 = 0;
                            while (i < r8) {
                                arrayList.add(stackTraceElement);
                                i2++;
                                if (i2 == 3) {
                                    break;
                                    break;
                                }
                            }
                            listQ = arrayList;
                        }
                        String strQ3 = AbstractC6552oM.Q(listQ, " | ", null, null, null, 62);
                        StringBuilder sbN3 = AbstractC0094Ax.n("TOOL ", r3, " THREW ", name3, ": ");
                        sbN3.append(message4);
                        sbN3.append(" @ ");
                        sbN3.append(strQ3);
                        AbstractC3806e6.c(sbN3.toString());
                        if (e instanceof JSONException) {
                            iL = AbstractC5868ln2.L(message, "No value for ", 0, false, 6);
                            if (iL >= 0) {
                                string = AbstractC5868ln2.s0(message.substring(iL + 13)).toString();
                                length = string.length();
                                while (i4 < length) {
                                    cCharAt = string.charAt(i4);
                                    if (Character.isLetterOrDigit(cCharAt)) {
                                    }
                                }
                                if (string.length() != 0) {
                                    strSubstring = string;
                                }
                            } else {
                                iL2 = AbstractC5868ln2.L(message, "[\"", 0, false, 6);
                                if (iL2 >= 0) {
                                    strSubstring = message.substring(i3, iL3);
                                }
                            }
                        }
                        if (strSubstring != null) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", r3, "' chalane ke liye '", strSubstring, "' chahiye, jo call me nahi aaya. User se poochho ya sahi value ke saath dobara bhejo."), false);
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put("_reason", "needs_input");
                            }
                        } else {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Error in ", r3, ": ", e.getMessage()), false);
                            if (!AbstractC8011tn2.o("error")) {
                                jSONObjectR.put("_reason", "error");
                            }
                        }
                    }
                    return jSONObjectR;
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    File file6 = AbstractC3806e6.a;
                    String name4 = e.getClass().getName();
                    String message5 = e.getMessage();
                    stackTrace = e.getStackTrace();
                    if (3 >= stackTrace.length) {
                        listQ = AbstractC0450Ei.Q(stackTrace);
                    } else {
                        arrayList = new ArrayList(3);
                        i2 = 0;
                        while (i < r8) {
                            arrayList.add(stackTraceElement);
                            i2++;
                            if (i2 == 3) {
                                break;
                                break;
                            }
                        }
                        listQ = arrayList;
                    }
                    String strQ4 = AbstractC6552oM.Q(listQ, " | ", null, null, null, 62);
                    StringBuilder sbN4 = AbstractC0094Ax.n("TOOL ", r3, " THREW ", name4, ": ");
                    sbN4.append(message5);
                    sbN4.append(" @ ");
                    sbN4.append(strQ4);
                    AbstractC3806e6.c(sbN4.toString());
                    if ((e instanceof JSONException) && (message = e.getMessage()) != null) {
                        iL = AbstractC5868ln2.L(message, "No value for ", 0, false, 6);
                        if (iL >= 0) {
                            string = AbstractC5868ln2.s0(message.substring(iL + 13)).toString();
                            length = string.length();
                            for (i4 = 0; i4 < length; i4++) {
                                cCharAt = string.charAt(i4);
                                if (Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                                    string = string.substring(0, i4);
                                    break;
                                }
                            }
                            if (string.length() != 0) {
                                strSubstring = string;
                            }
                        } else {
                            iL2 = AbstractC5868ln2.L(message, "[\"", 0, false, 6);
                            if (iL2 >= 0 && AbstractC5868ln2.x(message, "not found", false) && (iL3 = AbstractC5868ln2.L(message, "\"]", (i3 = iL2 + 2), false, 4)) > i3) {
                                strSubstring = message.substring(i3, iL3);
                            }
                        }
                    }
                    if (strSubstring != null) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", r3, "' chalane ke liye '", strSubstring, "' chahiye, jo call me nahi aaya. User se poochho ya sahi value ke saath dobara bhejo."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                    } else {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Error in ", r3, ": ", e.getMessage()), false);
                        if (!AbstractC8011tn2.o("error")) {
                            jSONObjectR.put("_reason", "error");
                        }
                    }
                    return jSONObjectR;
                }
                z4 = c6515oC2.W;
                z3 = c6515oC2.V;
                jSONObject3 = c6515oC2.U;
                str5 = c6515oC2.T;
                str4 = c6515oC2.S;
                c6783pC3 = (C6783pC2) c6515oC2.R;
                Gg3.i(objB);
                zBooleanValue2 = ((Boolean) objB).booleanValue();
                zBooleanValue = z4;
                z2 = z3;
                r4 = str5;
                jSONObject2 = jSONObject3;
                Set set = AbstractC3436ci0.a;
                if ((zBooleanValue || !zBooleanValue2) && !AbstractC3436ci0.a(r4)) {
                    if (zBooleanValue) {
                        str6 = "lease-stale";
                    } else {
                        str6 = "unlicensed";
                    }
                    File file7 = AbstractC3806e6.a;
                    AbstractC7896tN0.l("TOOL ", r4, " BLOCKED — ", str6);
                    c7854tC2 = C7854tC2.a;
                    InterfaceC0139Bi0 interfaceC0139Bi1 = c6783pC3.b;
                    c6515oC2.R = c7854tC2;
                    c6515oC2.S = null;
                    c6515oC2.T = null;
                    c6515oC2.U = null;
                    c6515oC2.Y = 0;
                    c6515oC2.b0 = 3;
                    objK = interfaceC0139Bi1.k(c6515oC2);
                    if (objK == xu) {
                        return xu;
                    }
                    c7854tC3 = c7854tC2;
                    objB = objK;
                    i5 = 0;
                    if (i5 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    c7854tC3.getClass();
                    return C7854tC2.b((String) objB, "unlicensed", z5);
                }
                it = c6783pC3.g.iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((InterfaceC3035bC2) next).a().contains(r4));
                r7 = (InterfaceC3035bC2) next;
                if (r7 == 0) {
                    File file8 = AbstractC3806e6.a;
                    AbstractC0094Ax.v("TOOL ", r4, " UNKNOWN — no suite owns it");
                    AtomicInteger atomicInteger3 = AbstractC5733lI0.a;
                    AbstractC5733lI0.c("find_tool_miss", "name=".concat(r4));
                    r0 = (C5443kC2) c6783pC3.j.getValue();
                    Map map = C5443kC2.d;
                    ArrayList arrayListD = r0.d(5, r4);
                    zIsEmpty = arrayListD.isEmpty();
                    listE = arrayListD;
                    if (zIsEmpty) {
                        listE = r0.e(5, r4);
                    }
                    arrayList2 = new ArrayList(AbstractC7088qM.r(listE, 10));
                    it2 = listE.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((C4105fC2) it2.next()).a);
                    }
                    if (arrayList2.isEmpty()) {
                        strF = AbstractC6079mb1.e("Unknown tool: ", r4, " — find_tool se sahi naam dhoondo.");
                    } else {
                        strF = AbstractC6079mb1.f("Unknown tool: ", r4, ". Shayad inme se koi: ", AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62), ". find_tool se confirm karke run_tool dobara chalao.");
                    }
                    return AbstractC0094Ax.r("success", "message", strF, false);
                }
                if (!z2 || (AbstractC2894ag3.b(str4, "run_tool") && !r4.equals(str4))) {
                    c6783pC3.e.k(r4);
                    c7051qC2 = C7051qC2.a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    synchronized (c7051qC2) {
                        if (AbstractC8011tn2.o(r4) && !C7051qC2.e.contains(r4)) {
                            ArrayList arrayList3 = C7051qC2.d;
                            AbstractC8159uM.w(arrayList3, new C7419rb2(r4, 18), true);
                            arrayList3.add(0, new C5911ly1(r4, Long.valueOf(jCurrentTimeMillis)));
                            while (true) {
                                ArrayList arrayList4 = C7051qC2.d;
                                if (arrayList4.size() <= 8) {
                                    break;
                                }
                                arrayList4.remove(arrayList4.size() - 1);
                            }
                        }
                    }
                } else if (!n.contains(r4)) {
                    c6783pC3.f.k(r4);
                }
                try {
                    if (!q.contains(r4)) {
                        c6515oC2.R = r4;
                        c6515oC2.S = null;
                        c6515oC2.T = null;
                        c6515oC2.U = null;
                        c6515oC2.b0 = 5;
                        objB = r7.b(r4, jSONObject2, c6515oC2);
                        if (objB == xu) {
                            return xu;
                        }
                        r3 = r4;
                        jSONObjectR = (JSONObject) objB;
                        r3 = r3;
                        AtomicInteger atomicInteger4 = AbstractC5733lI0.a;
                        AbstractC5733lI0.c("t7", "tool-done name=" + r3 + " ok=" + jSONObjectR.optBoolean("success"));
                        return jSONObjectR;
                    }
                    String strF2 = AbstractC3162bg3.f(r4, jSONObject2);
                    i6 = c6783pC3.m.d;
                    CQ1 cq1 = c6783pC3.m;
                    C4 c4 = new C4(r7, r4, jSONObject2, null, 7);
                    c6515oC2.R = c6783pC3;
                    c6515oC2.S = r4;
                    c6515oC2.T = null;
                    c6515oC2.U = null;
                    c6515oC2.Y = i6;
                    c6515oC2.b0 = 4;
                    objB = cq1.b(strF2, c4, c6515oC2);
                    if (objB == xu) {
                        return xu;
                    }
                    i7 = i6;
                    c6783pC4 = c6783pC3;
                    r2 = r4;
                    jSONObjectR = (JSONObject) objB;
                    if (c6783pC4.m.d != i7) {
                        File file9 = AbstractC3806e6.a;
                        AbstractC3806e6.c("TOOL " + r2 + " REFIRE — answered from the first call");
                    }
                    r3 = r2;
                    AtomicInteger atomicInteger5 = AbstractC5733lI0.a;
                    AbstractC5733lI0.c("t7", "tool-done name=" + r3 + " ok=" + jSONObjectR.optBoolean("success"));
                    return jSONObjectR;
                } catch (Exception e4) {
                    e = e4;
                    r3 = r4;
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    File file10 = AbstractC3806e6.a;
                    String name5 = e.getClass().getName();
                    String message6 = e.getMessage();
                    stackTrace = e.getStackTrace();
                    if (3 >= stackTrace.length) {
                        listQ = AbstractC0450Ei.Q(stackTrace);
                    } else {
                        arrayList = new ArrayList(3);
                        i2 = 0;
                        while (i < r8) {
                            arrayList.add(stackTraceElement);
                            i2++;
                            if (i2 == 3) {
                                break;
                                break;
                            }
                        }
                        listQ = arrayList;
                    }
                    String strQ5 = AbstractC6552oM.Q(listQ, " | ", null, null, null, 62);
                    StringBuilder sbN5 = AbstractC0094Ax.n("TOOL ", r3, " THREW ", name5, ": ");
                    sbN5.append(message6);
                    sbN5.append(" @ ");
                    sbN5.append(strQ5);
                    AbstractC3806e6.c(sbN5.toString());
                    if (e instanceof JSONException) {
                        iL = AbstractC5868ln2.L(message, "No value for ", 0, false, 6);
                        if (iL >= 0) {
                            string = AbstractC5868ln2.s0(message.substring(iL + 13)).toString();
                            length = string.length();
                            while (i4 < length) {
                                cCharAt = string.charAt(i4);
                                if (Character.isLetterOrDigit(cCharAt)) {
                                }
                            }
                            if (string.length() != 0) {
                                strSubstring = string;
                            }
                        } else {
                            iL2 = AbstractC5868ln2.L(message, "[\"", 0, false, 6);
                            if (iL2 >= 0) {
                                strSubstring = message.substring(i3, iL3);
                            }
                        }
                    }
                    if (strSubstring != null) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", r3, "' chalane ke liye '", strSubstring, "' chahiye, jo call me nahi aaya. User se poochho ya sahi value ke saath dobara bhejo."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                    } else {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Error in ", r3, ": ", e.getMessage()), false);
                        if (!AbstractC8011tn2.o("error")) {
                            jSONObjectR.put("_reason", "error");
                        }
                    }
                }
            }
            zBooleanValue = ((Boolean) objB).booleanValue();
            AtomicInteger atomicInteger6 = AbstractC5733lI0.a;
            AbstractC5733lI0.c("t6.5", "license-gate ms=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
            InterfaceC0139Bi0 interfaceC0139Bi2 = c6783pC2.c;
            if (interfaceC0139Bi2 != null) {
                c6515oC2.R = c6783pC2;
                c6515oC2.S = str2;
                c6515oC2.T = str3;
                c6515oC2.U = jSONObject2;
                c6515oC2.V = z2;
                c6515oC2.W = zBooleanValue;
                c6515oC2.b0 = 2;
                Object objK3 = interfaceC0139Bi2.k(c6515oC2);
                if (objK3 == xu) {
                    return xu;
                }
                z3 = z2;
                jSONObject3 = jSONObject2;
                str5 = str3;
                str4 = str2;
                z4 = zBooleanValue;
                objB = objK3;
                c6783pC3 = c6783pC2;
                zBooleanValue2 = ((Boolean) objB).booleanValue();
                zBooleanValue = z4;
                z2 = z3;
                r4 = str5;
                jSONObject2 = jSONObject3;
            } else {
                r4 = str3;
                str4 = str2;
                c6783pC3 = c6783pC2;
                zBooleanValue2 = true;
            }
            Set set2 = AbstractC3436ci0.a;
            if (zBooleanValue) {
                if (zBooleanValue) {
                    str6 = "unlicensed";
                } else {
                    str6 = "lease-stale";
                }
                File file11 = AbstractC3806e6.a;
                AbstractC7896tN0.l("TOOL ", r4, " BLOCKED — ", str6);
                c7854tC2 = C7854tC2.a;
                InterfaceC0139Bi0 interfaceC0139Bi3 = c6783pC3.b;
                c6515oC2.R = c7854tC2;
                c6515oC2.S = null;
                c6515oC2.T = null;
                c6515oC2.U = null;
                c6515oC2.Y = 0;
                c6515oC2.b0 = 3;
                objK = interfaceC0139Bi3.k(c6515oC2);
                if (objK == xu) {
                    return xu;
                }
                c7854tC3 = c7854tC2;
                objB = objK;
                i5 = 0;
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                c7854tC3.getClass();
                return C7854tC2.b((String) objB, "unlicensed", z5);
            }
            if (zBooleanValue) {
                str6 = "unlicensed";
            } else {
                str6 = "lease-stale";
            }
            File file12 = AbstractC3806e6.a;
            AbstractC7896tN0.l("TOOL ", r4, " BLOCKED — ", str6);
            c7854tC2 = C7854tC2.a;
            InterfaceC0139Bi0 interfaceC0139Bi4 = c6783pC3.b;
            c6515oC2.R = c7854tC2;
            c6515oC2.S = null;
            c6515oC2.T = null;
            c6515oC2.U = null;
            c6515oC2.Y = 0;
            c6515oC2.b0 = 3;
            objK = interfaceC0139Bi4.k(c6515oC2);
            if (objK == xu) {
                return xu;
            }
            c7854tC3 = c7854tC2;
            objB = objK;
            i5 = 0;
            if (i5 != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            c7854tC3.getClass();
            return C7854tC2.b((String) objB, "unlicensed", z5);
            it = c6783pC3.g.iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((InterfaceC3035bC2) next).a().contains(r4));
            r7 = (InterfaceC3035bC2) next;
            if (r7 == 0) {
                File file13 = AbstractC3806e6.a;
                AbstractC0094Ax.v("TOOL ", r4, " UNKNOWN — no suite owns it");
                AtomicInteger atomicInteger7 = AbstractC5733lI0.a;
                AbstractC5733lI0.c("find_tool_miss", "name=".concat(r4));
                r0 = (C5443kC2) c6783pC3.j.getValue();
                Map map2 = C5443kC2.d;
                ArrayList arrayListD2 = r0.d(5, r4);
                zIsEmpty = arrayListD2.isEmpty();
                listE = arrayListD2;
                if (zIsEmpty) {
                    listE = r0.e(5, r4);
                }
                arrayList2 = new ArrayList(AbstractC7088qM.r(listE, 10));
                it2 = listE.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((C4105fC2) it2.next()).a);
                }
                if (arrayList2.isEmpty()) {
                    strF = AbstractC6079mb1.e("Unknown tool: ", r4, " — find_tool se sahi naam dhoondo.");
                } else {
                    strF = AbstractC6079mb1.f("Unknown tool: ", r4, ". Shayad inme se koi: ", AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62), ". find_tool se confirm karke run_tool dobara chalao.");
                }
                return AbstractC0094Ax.r("success", "message", strF, false);
            }
            if (z2) {
                c6783pC3.e.k(r4);
                c7051qC2 = C7051qC2.a;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                synchronized (c7051qC2) {
                    if (AbstractC8011tn2.o(r4)) {
                    }
                }
            } else {
                c6783pC3.e.k(r4);
                c7051qC2 = C7051qC2.a;
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                synchronized (c7051qC2) {
                    if (AbstractC8011tn2.o(r4)) {
                    }
                }
            }
            if (!q.contains(r4)) {
                String strF3 = AbstractC3162bg3.f(r4, jSONObject2);
                i6 = c6783pC3.m.d;
                CQ1 cq2 = c6783pC3.m;
                C4 c5 = new C4(r7, r4, jSONObject2, null, 7);
                c6515oC2.R = c6783pC3;
                c6515oC2.S = r4;
                c6515oC2.T = null;
                c6515oC2.U = null;
                c6515oC2.Y = i6;
                c6515oC2.b0 = 4;
                objB = cq2.b(strF3, c5, c6515oC2);
                if (objB == xu) {
                    return xu;
                }
                i7 = i6;
                c6783pC4 = c6783pC3;
                r2 = r4;
                jSONObjectR = (JSONObject) objB;
                if (c6783pC4.m.d != i7) {
                    File file14 = AbstractC3806e6.a;
                    AbstractC3806e6.c("TOOL " + r2 + " REFIRE — answered from the first call");
                }
                r3 = r2;
                AtomicInteger atomicInteger8 = AbstractC5733lI0.a;
                AbstractC5733lI0.c("t7", "tool-done name=" + r3 + " ok=" + jSONObjectR.optBoolean("success"));
            } else {
                c6515oC2.R = r4;
                c6515oC2.S = null;
                c6515oC2.T = null;
                c6515oC2.U = null;
                c6515oC2.b0 = 5;
                objB = r7.b(r4, jSONObject2, c6515oC2);
                if (objB == xu) {
                    return xu;
                }
                r3 = r4;
                jSONObjectR = (JSONObject) objB;
                r3 = r3;
                AtomicInteger atomicInteger9 = AbstractC5733lI0.a;
                AbstractC5733lI0.c("t7", "tool-done name=" + r3 + " ok=" + jSONObjectR.optBoolean("success"));
            }
            return jSONObjectR;
        } catch (Exception e5) {
            e = e5;
        }
    }

    public final JSONArray f(boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        int i2;
        JSONArray jSONArrayD = d(this.g);
        boolean z3 = z2 && !z;
        if (z3) {
            ArrayList arrayList3 = r;
            arrayList = new ArrayList();
            for (Object obj : arrayList3) {
                if (AbstractC3436ci0.a((String) obj)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = r;
        }
        if (z3) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("TOOLS free tier declared=" + arrayList.size() + " of=" + r.size());
        }
        Set setT0 = AbstractC6552oM.t0(arrayList);
        C7051qC2 c7051qC2 = C7051qC2.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (c7051qC2) {
            try {
                ArrayList arrayList4 = C7051qC2.c;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : arrayList4) {
                    if (jCurrentTimeMillis - ((Number) ((C5911ly1) obj2).P).longValue() <= 1800000) {
                        arrayList5.add(obj2);
                    }
                }
                arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList5, 10));
                Iterator it = arrayList5.iterator();
                while (it.hasNext()) {
                    arrayList2.add((String) ((C5911ly1) it.next()).O);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayD.length());
        ArrayList arrayList6 = new ArrayList();
        YB0 it2 = zb0O.iterator();
        while (true) {
            if (!it2.Q) {
                break;
            }
            JSONObject jSONObjectOptJSONObject = jSONArrayD.optJSONObject(it2.a());
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("name") : null;
            if (strOptString != null) {
                arrayList6.add(strOptString);
            }
        }
        Set setT1 = AbstractC6552oM.t0(arrayList6);
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            Iterator it3 = arrayList.iterator();
            i = 0;
            while (it3.hasNext()) {
                if ((!setT1.contains((String) it3.next())) && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        Set set = z2 ? AbstractC3436ci0.b : V50.O;
        ArrayList arrayListC0 = AbstractC6552oM.c0(z3 ? Q50.O : (List) this.d.a(), AbstractC6552oM.c0(arrayList2, AbstractC6552oM.q0(set)));
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : arrayListC0) {
            String str = (String) obj3;
            if (!setT0.contains(str) && !n.contains(str)) {
                arrayList7.add(obj3);
            }
        }
        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.C(arrayList7), i + 6);
        JSONArray jSONArray = new JSONArray();
        HashMap map = new HashMap();
        int length = jSONArrayD.length();
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayD.optJSONObject(i3);
            if (jSONObjectOptJSONObject2 != null) {
                String strOptString2 = jSONObjectOptJSONObject2.optString("name");
                if (setT0.contains(strOptString2) || listL0.contains(strOptString2)) {
                    map.put(strOptString2, jSONObjectOptJSONObject2);
                } else if (n.contains(strOptString2)) {
                    map.put(strOptString2, jSONObjectOptJSONObject2);
                }
            }
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            JSONObject jSONObject = (JSONObject) map.get((String) it4.next());
            if (jSONObject != null) {
                jSONArray.put(jSONObject);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj4 : listL0) {
            if (map.get((String) obj4) != null) {
                arrayList8.add(obj4);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj5 : arrayList8) {
            if (arrayList2.contains((String) obj5)) {
                arrayList9.add(obj5);
            }
        }
        if (!arrayList9.isEmpty()) {
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("TOOL rescue-declared ".concat(AbstractC6552oM.Q(arrayList9, ",", null, null, null, 62)));
        }
        Iterator it5 = arrayList8.iterator();
        while (it5.hasNext()) {
            JSONObject jSONObject2 = (JSONObject) map.get((String) it5.next());
            if (jSONObject2 != null) {
                jSONArray.put(jSONObject2);
            }
        }
        ArrayList arrayList10 = new ArrayList();
        for (Object obj6 : arrayList8) {
            if (!set.contains((String) obj6)) {
                arrayList10.add(obj6);
            }
        }
        if (!arrayList10.isEmpty()) {
            File file3 = AbstractC3806e6.a;
            AbstractC0094Ax.v("TOOL promoted ", AbstractC6552oM.Q(arrayList10, ",", null, null, null, 62), " — earned Tier-0 on this device");
        }
        ArrayList arrayList11 = new ArrayList();
        for (Object obj7 : arrayList8) {
            if (set.contains((String) obj7)) {
                arrayList11.add(obj7);
            }
        }
        if (!arrayList11.isEmpty()) {
            File file4 = AbstractC3806e6.a;
            AbstractC3806e6.c("TOOLS free in_part declared=".concat(AbstractC6552oM.Q(arrayList11, ",", null, null, null, 62)));
        }
        List list = n;
        if ((list instanceof Collection) && list.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it6 = list.iterator();
            i2 = 0;
            while (it6.hasNext()) {
                if (map.get((String) it6.next()) != null && (i2 = i2 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        int i4 = 86 - i2;
        if (jSONArray.length() > i4) {
            ZB0 zb0O2 = AbstractC9316yf3.o(i4, jSONArray.length());
            ArrayList arrayList12 = new ArrayList();
            YB0 it7 = zb0O2.iterator();
            while (it7.Q) {
                JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(it7.a());
                String strOptString3 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("name") : null;
                if (strOptString3 != null) {
                    arrayList12.add(strOptString3);
                }
            }
            File file5 = AbstractC3806e6.a;
            AbstractC3806e6.c("TOOL BUDGET " + (jSONArray.length() + i2) + "/86 — dropped " + AbstractC6552oM.Q(arrayList12, ",", null, null, null, 62));
            while (jSONArray.length() > i4) {
                jSONArray.remove(jSONArray.length() - 1);
            }
        }
        Iterator it8 = n.iterator();
        while (it8.hasNext()) {
            JSONObject jSONObject3 = (JSONObject) map.get((String) it8.next());
            if (jSONObject3 != null) {
                jSONArray.put(jSONObject3);
            }
        }
        ZB0 zb0O3 = AbstractC9316yf3.o(0, jSONArray.length());
        ArrayList arrayList13 = new ArrayList();
        YB0 it9 = zb0O3.iterator();
        while (it9.Q) {
            JSONObject jSONObjectOptJSONObject4 = jSONArray.optJSONObject(it9.a());
            String strOptString4 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optString("name") : null;
            if (strOptString4 != null) {
                arrayList13.add(strOptString4);
            }
        }
        ArrayList arrayList14 = new ArrayList();
        for (Object obj8 : arrayList13) {
            if (!AbstractC8011tn2.o((String) obj8)) {
                arrayList14.add(obj8);
            }
        }
        this.i = AbstractC6552oM.t0(arrayList14);
        ArrayList arrayList15 = this.g;
        ArrayList arrayList16 = new ArrayList();
        Iterator it10 = arrayList15.iterator();
        while (it10.hasNext()) {
            AbstractC8159uM.u(((InterfaceC3035bC2) it10.next()).a(), arrayList16);
        }
        Set setT2 = AbstractC6552oM.t0(arrayList16);
        ArrayList arrayList17 = new ArrayList();
        for (Object obj9 : arrayList) {
            String str2 = (String) obj9;
            if (!map.containsKey(str2) && !setT2.contains(str2)) {
                arrayList17.add(obj9);
            }
        }
        if (true ^ arrayList17.isEmpty()) {
            File file6 = AbstractC3806e6.a;
            AbstractC0094Ax.v("TOOL TIER0 MISSING ", AbstractC6552oM.Q(arrayList17, ",", null, null, null, 62), " — reachable only via find_tool");
        }
        return jSONArray;
    }

    public final C5911ly1 g(String str, JSONObject jSONObject) throws JSONException {
        String str2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Iterator<String> itKeys;
        Object next;
        Object next2;
        Object nu1;
        JSONObject jSONObject2 = jSONObject;
        if (!str.equals("run_tool")) {
            return new C5911ly1(str, jSONObject2);
        }
        Iterator<String> itKeys2 = jSONObject.keys();
        while (itKeys2.hasNext()) {
            String next3 = itKeys2.next();
            if (!AbstractC2894ag3.b(AbstractC7956tb3.s(next3), next3)) {
                JSONObject jSONObject3 = new JSONObject();
                Iterator<String> itKeys3 = jSONObject.keys();
                while (itKeys3.hasNext()) {
                    String next4 = itKeys3.next();
                    if (AbstractC2894ag3.b(AbstractC7956tb3.s(next4), next4)) {
                        jSONObject3.put(next4, jSONObject2.get(next4));
                    }
                }
                Iterator<String> itKeys4 = jSONObject.keys();
                while (itKeys4.hasNext()) {
                    String next5 = itKeys4.next();
                    String strS = AbstractC7956tb3.s(next5);
                    if (!AbstractC2894ag3.b(strS, next5) && strS.length() > 0 && !jSONObject3.has(strS)) {
                        jSONObject3.put(strS, jSONObject2.get(next5));
                    }
                }
                jSONObject2 = jSONObject3;
                break;
            }
        }
        String strT = AbstractC7956tb3.t(jSONObject2.optString("tool"));
        String strT2 = strT.length() == 0 ? AbstractC7956tb3.t(jSONObject2.optString("name")) : strT;
        if (strT2.length() == 0 || strT2.equals("run_tool")) {
            return new C5911ly1(str, jSONObject2);
        }
        HashSet hashSet = new HashSet(PU0.f(4));
        AbstractC0450Ei.O(new String[]{"tool", "args_json", "text_arg", "text"}, hashSet);
        if (strT.length() == 0) {
            hashSet.add("name");
        }
        JSONObject jSONObject4 = new JSONObject();
        Iterator<String> itKeys5 = jSONObject2.keys();
        while (itKeys5.hasNext()) {
            String next6 = itKeys5.next();
            if (!hashSet.contains(next6)) {
                jSONObject4.put(next6, jSONObject2.get(next6));
            }
        }
        String strJ = AbstractC0094Ax.j("args_json", jSONObject2);
        if (strJ.length() > 0 && !strJ.equals("{}")) {
            try {
                nu1 = new JSONObject(strJ);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (OU1.a(nu1) != null) {
                try {
                    nu1 = new JSONObject(AbstractC7956tb3.v(strJ));
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
            }
            if (OU1.a(nu1) != null) {
                File file = AbstractC3806e6.a;
                int length = jSONObject4.length();
                String strP0 = AbstractC5868ln2.p0(160, strJ);
                StringBuilder sbL = AbstractC1329Mu.l("run_tool ARGS UNPARSEABLE for '", length, strT2, "' — falling back to ", " sibling arg(s): ");
                sbL.append(strP0);
                AbstractC3806e6.c(sbL.toString());
                nu1 = new JSONObject();
            }
            JSONObject jSONObject5 = (JSONObject) nu1;
            Iterator<String> itKeys6 = jSONObject5.keys();
            while (itKeys6.hasNext()) {
                String next7 = itKeys6.next();
                jSONObject4.put(next7, jSONObject5.get(next7));
            }
        }
        String strJ2 = AbstractC0094Ax.j("text_arg", jSONObject2);
        if (strJ2.length() > 0 && jSONObject2.has("text")) {
            jSONObject4.put(strJ2, jSONObject2.optString("text"));
        } else if (jSONObject2.has("text") && !jSONObject4.has("text")) {
            jSONObject4.put("text", jSONObject2.get("text"));
        }
        JSONObject jSONObjectC = c(strT2);
        boolean z = true;
        if (jSONObjectC != null && (jSONObjectOptJSONObject = jSONObjectC.optJSONObject("parameters")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("properties")) != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
            Set setP = Z42.p(Z42.d(itKeys));
            if (!setP.isEmpty()) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("required");
                ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0);
                ArrayList arrayList = new ArrayList();
                YB0 it = zb0O.iterator();
                while (it.Q) {
                    String strOptString = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optString(it.a()) : null;
                    if (strOptString != null) {
                        arrayList.add(strOptString);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!AbstractC8011tn2.o((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                C5766lQ1 c5766lQ1 = new C5766lQ1();
                List listO = Z42.o(Z42.f(Z42.d(jSONObject4.keys()), new C4395gI0(setP, 4)));
                c5766lQ1.O = listO;
                if (!((ArrayList) listO).isEmpty() && !b(arrayList2, jSONObject4).isEmpty()) {
                    for (String str3 : AbstractC6552oM.q0((Iterable) c5766lQ1.O)) {
                        Iterator it2 = b(arrayList2, jSONObject4).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                        } while (!AbstractC8011tn2.n((String) next2, str3));
                        String str4 = (String) next2;
                        if (str4 != null) {
                            a(jSONObject4, c5766lQ1, strT2, str3, str4, "same name");
                            c5766lQ1 = c5766lQ1;
                        }
                    }
                    C5766lQ1 c5766lQ2 = c5766lQ1;
                    for (String str5 : AbstractC6552oM.q0((Iterable) c5766lQ2.O)) {
                        if (str5.length() >= 3) {
                            ArrayList arrayListB = b(arrayList2, jSONObject4);
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : arrayListB) {
                                Locale locale = Locale.ROOT;
                                String lowerCase = ((String) obj2).toLowerCase(locale);
                                String lowerCase2 = str5.toLowerCase(locale);
                                if (AbstractC5868ln2.x(lowerCase, lowerCase2, false) || AbstractC5868ln2.x(lowerCase2, lowerCase, false)) {
                                    arrayList3.add(obj2);
                                }
                            }
                            Iterator it3 = arrayList3.iterator();
                            if (it3.hasNext()) {
                                next = it3.next();
                                if (it3.hasNext()) {
                                    int iAbs = Math.abs(((String) next).length() - str5.length());
                                    do {
                                        Object next8 = it3.next();
                                        int iAbs2 = Math.abs(((String) next8).length() - str5.length());
                                        if (iAbs > iAbs2) {
                                            next = next8;
                                            iAbs = iAbs2;
                                        }
                                    } while (it3.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            String str6 = (String) next;
                            if (str6 != null) {
                                a(jSONObject4, c5766lQ2, strT2, str5, str6, "name match");
                            }
                        }
                    }
                    ArrayList arrayListB2 = b(arrayList2, jSONObject4);
                    if (arrayListB2.size() == 1 && ((List) c5766lQ2.O).size() == 1) {
                        String str7 = (String) AbstractC6552oM.I((List) c5766lQ2.O);
                        String str8 = (String) AbstractC6552oM.I(arrayListB2);
                        jSONObject4.put(str8, jSONObject4.get(str7));
                        jSONObject4.remove(str7);
                        File file2 = AbstractC3806e6.a;
                        AbstractC0094Ax.z(AbstractC0094Ax.n("  run_tool: '", str7, "' adopted as '", str8, "' for "), strT2, " (only candidate)");
                    } else if ((!arrayListB2.isEmpty()) && (!((Collection) c5766lQ2.O).isEmpty())) {
                        File file3 = AbstractC3806e6.a;
                        AbstractC0094Ax.z(AbstractC0094Ax.n("  run_tool: ", strT2, " still missing [", AbstractC6552oM.Q(arrayListB2, ",", null, null, null, 62), "]; unclaimed ["), AbstractC6552oM.Q((Iterable) c5766lQ2.O, ",", null, null, null, 62), "] — too ambiguous to map");
                    }
                }
            }
        }
        File file4 = AbstractC3806e6.a;
        String strI = Z42.i(Z42.d(jSONObject4.keys()), ",", null, 62);
        if (jSONObject4.length() > 0) {
            str2 = "";
        } else {
            JSONObject jSONObjectC2 = c(strT2);
            JSONObject jSONObjectOptJSONObject3 = jSONObjectC2 != null ? jSONObjectC2.optJSONObject("parameters") : null;
            if (jSONObjectOptJSONObject3 != null) {
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject3.optJSONArray("required");
                z = (jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0) > 0;
            }
            str2 = z ? " EMPTY — the target will refuse for a missing arg" : " (none sent, none required)";
        }
        StringBuilder sbN = AbstractC0094Ax.n("run_tool -> ", strT2, " args=[", strI, "]");
        sbN.append(str2);
        AbstractC3806e6.c(sbN.toString());
        return new C5911ly1(strT2, jSONObject4);
    }
}
