package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: cC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3302cC2 {
    public static final C3302cC2 a = new C3302cC2();
    public static final List b = AbstractC6820pM.i("find_tool", "run_tool", "get_current_time", "go_to_sleep", "search_web", "set_user_name");
    public static final Map c = PU0.g(new C5911ly1("use_skill", "declPatchUseSkill"), new C5911ly1("run_mission", "declPatchRunMission"), new C5911ly1("ask_my_pc", "declPatchAskMyPc"), new C5911ly1("add_reminder", "declPatchAddReminder"), new C5911ly1("make_call", "declPatchMakeCall"), new C5911ly1("create_document", "declPatchCreateDocument"), new C5911ly1("update_website", "declPatchUpdateWebsite"), new C5911ly1("read_document", "declPatchReadDocument"), new C5911ly1("schedule_task", "declPatchScheduleTask"), new C5911ly1("maya_settings", "declPatchMayaSettings"));
    public static final Map d = Collections.singletonMap("schedule_task", "declPatchScheduleTaskWindow");
    public static volatile Map e;
    public static volatile String f;
    public static volatile Map g;

    static {
        R50 r50 = R50.O;
        e = r50;
        f = "";
        g = r50;
    }

    public static boolean a() {
        return !e.isEmpty();
    }

    public static boolean b(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        HashMap map = new HashMap(jSONObject.length());
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject == null || !AbstractC2894ag3.b(jSONObjectOptJSONObject.optString("name"), next)) {
                return false;
            }
            map.put(next, jSONObjectOptJSONObject.toString());
        }
        if (!map.keySet().containsAll(b)) {
            return false;
        }
        HashMap map2 = new HashMap();
        if (jSONObject2 != null) {
            Iterator<String> itKeys2 = jSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                String strOptString = jSONObject2.optString(next2);
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    map2.put(next2, strOptString);
                }
            }
        }
        e = map;
        g = map2;
        f = str;
        return true;
    }

    public static String c(String str, C5911ly1... c5911ly1Arr) {
        Map mapSingletonMap;
        String str2 = (String) g.get(str);
        if (str2 == null) {
            return null;
        }
        if (c5911ly1Arr.length == 0) {
            return str2;
        }
        int length = c5911ly1Arr.length;
        if (length == 0) {
            mapSingletonMap = R50.O;
        } else if (length != 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(PU0.f(c5911ly1Arr.length));
            PU0.i(linkedHashMap, c5911ly1Arr);
            mapSingletonMap = linkedHashMap;
        } else {
            C5911ly1 c5911ly1 = c5911ly1Arr[0];
            mapSingletonMap = Collections.singletonMap(c5911ly1.O, c5911ly1.P);
        }
        return AbstractC7864tF0.d(new C7823t6(mapSingletonMap, 4), str2);
    }
}
