package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.MissingFormatArgumentException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: Zo1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2659Zo1 implements InterfaceC1906Si0, KM1, InterfaceC3422cf1, InterfaceC0534Fd, ES1, InterfaceC1108Kq1 {
    public final /* synthetic */ int O;
    public final Object P;

    public /* synthetic */ C2659Zo1(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    public static final C1372Ne2 c(C2659Zo1 c2659Zo1, BufferedReader bufferedReader, Writer writer, String str) throws IOException {
        C1372Ne2 c1372Ne2H;
        c2659Zo1.getClass();
        boolean zX = AbstractC5868ln2.x(str, "PLAIN", true);
        boolean zX2 = AbstractC5868ln2.x(str, "LOGIN", true);
        R40 r40 = (R40) c2659Zo1.P;
        String str2 = r40.a;
        String str3 = r40.b;
        if (!zX || zX2) {
            C1372Ne2 c1372Ne2H2 = h(bufferedReader, writer, "AUTH LOGIN", 334);
            if (c1372Ne2H2 == null) {
                c1372Ne2H2 = h(bufferedReader, writer, Base64.getEncoder().encodeToString(str2.getBytes(StandardCharsets.UTF_8)), 334);
            }
            c1372Ne2H = c1372Ne2H2 == null ? h(bufferedReader, writer, Base64.getEncoder().encodeToString(str3.getBytes(StandardCharsets.UTF_8)), 235) : c1372Ne2H2;
        } else {
            c1372Ne2H = h(bufferedReader, writer, "AUTH PLAIN ".concat(Base64.getEncoder().encodeToString(AbstractC1258Mc0.j("\u0000", str2, "\u0000", str3).getBytes(StandardCharsets.UTF_8))), 235);
        }
        if (c1372Ne2H == null) {
            return null;
        }
        String str4 = c1372Ne2H.a;
        return (AbstractC5868ln2.x(str4, "535", false) || AbstractC5868ln2.x(str4, "534", false) || AbstractC5868ln2.x(str4, "password", true)) ? new C1372Ne2("Email ka login reject ho gaya. Normal account password kaam nahi karta — Gmail me 2-Step Verification on karke 'App password' banao aur wahi Settings → Email me daalo.", true) : c1372Ne2H;
    }

    public static final C1372Ne2 d(C2659Zo1 c2659Zo1, String str) {
        c2659Zo1.getClass();
        return new C1372Ne2(str.concat(" ka TLS certificate us host ka nahi nikla — connection beech me koi pakad raha hai. Password NAHI bheja. Doosre network pe try karo (mobile data), aur Settings > Email me host/port dobara check karo."), true);
    }

    public static final String f(C2659Zo1 c2659Zo1, BufferedReader bufferedReader, Writer writer) throws IOException {
        w(writer, "EHLO ".concat(AbstractC5868ln2.h0(((R40) c2659Zo1.P).a, '@', "maya.local")));
        C5911ly1 c5911ly1U = u(bufferedReader);
        int iIntValue = ((Number) c5911ly1U.O).intValue();
        String str = (String) c5911ly1U.P;
        if (iIntValue == 250) {
            return str;
        }
        return null;
    }

    public static final boolean g(C2659Zo1 c2659Zo1, String str, SSLSocket sSLSocket) {
        Object nu1;
        c2659Zo1.getClass();
        try {
            nu1 = Boolean.valueOf(HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSocket.getSession()));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (OU1.a(nu1) != null) {
            nu1 = Boolean.FALSE;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public static C1372Ne2 h(BufferedReader bufferedReader, Writer writer, String str, int... iArr) throws IOException {
        w(writer, str);
        return j(bufferedReader, Arrays.copyOf(iArr, iArr.length));
    }

    public static void i(C7715sh0 c7715sh0) {
        c7715sh0.w("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c7715sh0.w("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        c7715sh0.w("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        c7715sh0.w("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        c7715sh0.w("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        c7715sh0.w("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        c7715sh0.w("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c7715sh0.w("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        c7715sh0.w("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c7715sh0.w("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c7715sh0.w("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        c7715sh0.w("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        c7715sh0.w("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        c7715sh0.w("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        c7715sh0.w("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
    }

    public static C1372Ne2 j(BufferedReader bufferedReader, int... iArr) throws IOException {
        C5911ly1 c5911ly1U = u(bufferedReader);
        int iIntValue = ((Number) c5911ly1U.O).intValue();
        String str = (String) c5911ly1U.P;
        if (AbstractC0450Ei.P(iArr).contains(Integer.valueOf(iIntValue))) {
            return null;
        }
        String strC = AbstractC6079mb1.c(iIntValue, "SMTP ", ": ", AbstractC5868ln2.p0(160, str));
        boolean z = false;
        if (500 <= iIntValue && iIntValue < 600) {
            z = true;
        }
        return new C1372Ne2(strC, z);
    }

    public static boolean r(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    public static C3449cl0 s(C7715sh0 c7715sh0) {
        HashMap map = new HashMap(2);
        map.put("work_spec_id", new C1840Rr2(1, 1, "work_spec_id", "TEXT", null, true));
        map.put("prerequisite_id", new C1840Rr2(2, 1, "prerequisite_id", "TEXT", null, true));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new C1944Sr2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSet.add(new C1944Sr2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new C2152Ur2("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new C2152Ur2("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        C2256Vr2 c2256Vr2 = new C2256Vr2("Dependency", map, hashSet, hashSet2);
        C2256Vr2 c2256Vr2A = C2256Vr2.a(c7715sh0, "Dependency");
        if (!c2256Vr2.equals(c2256Vr2A)) {
            return new C3449cl0(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + c2256Vr2 + "\n Found:\n" + c2256Vr2A);
        }
        HashMap map2 = new HashMap(30);
        map2.put("id", new C1840Rr2(1, 1, "id", "TEXT", null, true));
        map2.put("state", new C1840Rr2(0, 1, "state", "INTEGER", null, true));
        map2.put("worker_class_name", new C1840Rr2(0, 1, "worker_class_name", "TEXT", null, true));
        map2.put("input_merger_class_name", new C1840Rr2(0, 1, "input_merger_class_name", "TEXT", null, true));
        map2.put("input", new C1840Rr2(0, 1, "input", "BLOB", null, true));
        map2.put("output", new C1840Rr2(0, 1, "output", "BLOB", null, true));
        map2.put("initial_delay", new C1840Rr2(0, 1, "initial_delay", "INTEGER", null, true));
        map2.put("interval_duration", new C1840Rr2(0, 1, "interval_duration", "INTEGER", null, true));
        map2.put("flex_duration", new C1840Rr2(0, 1, "flex_duration", "INTEGER", null, true));
        map2.put("run_attempt_count", new C1840Rr2(0, 1, "run_attempt_count", "INTEGER", null, true));
        map2.put("backoff_policy", new C1840Rr2(0, 1, "backoff_policy", "INTEGER", null, true));
        map2.put("backoff_delay_duration", new C1840Rr2(0, 1, "backoff_delay_duration", "INTEGER", null, true));
        map2.put("last_enqueue_time", new C1840Rr2(0, 1, "last_enqueue_time", "INTEGER", "-1", true));
        map2.put("minimum_retention_duration", new C1840Rr2(0, 1, "minimum_retention_duration", "INTEGER", null, true));
        map2.put("schedule_requested_at", new C1840Rr2(0, 1, "schedule_requested_at", "INTEGER", null, true));
        map2.put("run_in_foreground", new C1840Rr2(0, 1, "run_in_foreground", "INTEGER", null, true));
        map2.put("out_of_quota_policy", new C1840Rr2(0, 1, "out_of_quota_policy", "INTEGER", null, true));
        map2.put("period_count", new C1840Rr2(0, 1, "period_count", "INTEGER", "0", true));
        map2.put("generation", new C1840Rr2(0, 1, "generation", "INTEGER", "0", true));
        map2.put("next_schedule_time_override", new C1840Rr2(0, 1, "next_schedule_time_override", "INTEGER", "9223372036854775807", true));
        map2.put("next_schedule_time_override_generation", new C1840Rr2(0, 1, "next_schedule_time_override_generation", "INTEGER", "0", true));
        map2.put("stop_reason", new C1840Rr2(0, 1, "stop_reason", "INTEGER", "-256", true));
        map2.put("required_network_type", new C1840Rr2(0, 1, "required_network_type", "INTEGER", null, true));
        map2.put("requires_charging", new C1840Rr2(0, 1, "requires_charging", "INTEGER", null, true));
        map2.put("requires_device_idle", new C1840Rr2(0, 1, "requires_device_idle", "INTEGER", null, true));
        map2.put("requires_battery_not_low", new C1840Rr2(0, 1, "requires_battery_not_low", "INTEGER", null, true));
        map2.put("requires_storage_not_low", new C1840Rr2(0, 1, "requires_storage_not_low", "INTEGER", null, true));
        map2.put("trigger_content_update_delay", new C1840Rr2(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
        map2.put("trigger_max_content_delay", new C1840Rr2(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
        map2.put("content_uri_triggers", new C1840Rr2(0, 1, "content_uri_triggers", "BLOB", null, true));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new C2152Ur2("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new C2152Ur2("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        C2256Vr2 c2256Vr3 = new C2256Vr2("WorkSpec", map2, hashSet3, hashSet4);
        C2256Vr2 c2256Vr2A2 = C2256Vr2.a(c7715sh0, "WorkSpec");
        if (!c2256Vr3.equals(c2256Vr2A2)) {
            return new C3449cl0(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + c2256Vr3 + "\n Found:\n" + c2256Vr2A2);
        }
        HashMap map3 = new HashMap(2);
        map3.put("tag", new C1840Rr2(1, 1, "tag", "TEXT", null, true));
        map3.put("work_spec_id", new C1840Rr2(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new C1944Sr2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new C2152Ur2("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        C2256Vr2 c2256Vr4 = new C2256Vr2("WorkTag", map3, hashSet5, hashSet6);
        C2256Vr2 c2256Vr2A3 = C2256Vr2.a(c7715sh0, "WorkTag");
        if (!c2256Vr4.equals(c2256Vr2A3)) {
            return new C3449cl0(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + c2256Vr4 + "\n Found:\n" + c2256Vr2A3);
        }
        HashMap map4 = new HashMap(3);
        map4.put("work_spec_id", new C1840Rr2(1, 1, "work_spec_id", "TEXT", null, true));
        map4.put("generation", new C1840Rr2(2, 1, "generation", "INTEGER", "0", true));
        map4.put("system_id", new C1840Rr2(0, 1, "system_id", "INTEGER", null, true));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new C1944Sr2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        C2256Vr2 c2256Vr5 = new C2256Vr2("SystemIdInfo", map4, hashSet7, new HashSet(0));
        C2256Vr2 c2256Vr2A4 = C2256Vr2.a(c7715sh0, "SystemIdInfo");
        if (!c2256Vr5.equals(c2256Vr2A4)) {
            return new C3449cl0(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + c2256Vr5 + "\n Found:\n" + c2256Vr2A4);
        }
        HashMap map5 = new HashMap(2);
        map5.put("name", new C1840Rr2(1, 1, "name", "TEXT", null, true));
        map5.put("work_spec_id", new C1840Rr2(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new C1944Sr2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new C2152Ur2("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        C2256Vr2 c2256Vr6 = new C2256Vr2("WorkName", map5, hashSet8, hashSet9);
        C2256Vr2 c2256Vr2A5 = C2256Vr2.a(c7715sh0, "WorkName");
        if (!c2256Vr6.equals(c2256Vr2A5)) {
            return new C3449cl0(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + c2256Vr6 + "\n Found:\n" + c2256Vr2A5);
        }
        HashMap map6 = new HashMap(2);
        map6.put("work_spec_id", new C1840Rr2(1, 1, "work_spec_id", "TEXT", null, true));
        map6.put("progress", new C1840Rr2(0, 1, "progress", "BLOB", null, true));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new C1944Sr2("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        C2256Vr2 c2256Vr7 = new C2256Vr2("WorkProgress", map6, hashSet10, new HashSet(0));
        C2256Vr2 c2256Vr2A6 = C2256Vr2.a(c7715sh0, "WorkProgress");
        if (!c2256Vr7.equals(c2256Vr2A6)) {
            return new C3449cl0(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + c2256Vr7 + "\n Found:\n" + c2256Vr2A6);
        }
        HashMap map7 = new HashMap(2);
        map7.put("key", new C1840Rr2(1, 1, "key", "TEXT", null, true));
        map7.put("long_value", new C1840Rr2(0, 1, "long_value", "INTEGER", null, false));
        C2256Vr2 c2256Vr8 = new C2256Vr2("Preference", map7, new HashSet(0), new HashSet(0));
        C2256Vr2 c2256Vr2A7 = C2256Vr2.a(c7715sh0, "Preference");
        if (c2256Vr8.equals(c2256Vr2A7)) {
            return new C3449cl0(true, (String) null);
        }
        return new C3449cl0(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + c2256Vr8 + "\n Found:\n" + c2256Vr2A7);
    }

    public static C5911ly1 u(BufferedReader bufferedReader) throws IOException {
        String line;
        Integer numJ;
        StringBuilder sb = new StringBuilder();
        int iIntValue = 0;
        do {
            line = bufferedReader.readLine();
            if (line != null) {
                sb.append(line);
                sb.append('\n');
                if (line.length() >= 3 && (numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.p0(3, line))) != null) {
                    iIntValue = numJ.intValue();
                }
                if (line.length() < 4) {
                    break;
                }
            } else {
                break;
            }
        } while (line.charAt(3) == '-');
        return new C5911ly1(Integer.valueOf(iIntValue), AbstractC6494o8.l(sb));
    }

    public static void w(Writer writer, String str) throws IOException {
        writer.write(str + "\r\n");
        writer.flush();
    }

    public static void x(String str) {
        if (str.startsWith("gcm.n.")) {
            str.substring(6);
        }
    }

    @Override // defpackage.InterfaceC3422cf1
    public void a(MenuItem menuItem) {
        ((Toolbar) this.P).getClass();
    }

    @Override // defpackage.InterfaceC3422cf1
    public void b(MenuC3957ef1 menuC3957ef1) {
        C7535s2 c7535s2;
        Toolbar toolbar = (Toolbar) this.P;
        C8339v2 c8339v2 = toolbar.O.j0;
        if (c8339v2 == null || (c7535s2 = c8339v2.f0) == null || !c7535s2.b()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.x0.O).iterator();
            if (it.hasNext()) {
                AbstractC9355yo2.m(it.next());
                throw null;
            }
        }
    }

    @Override // defpackage.InterfaceC1906Si0
    public void e(Object obj) {
        String.format("Released audio source successfully: 0x%x", Integer.valueOf(((C0142Bj) this.P).hashCode()));
    }

    @Override // defpackage.KM1
    public Object get() {
        KI2 ki2 = (KI2) ((KM1) this.P).get();
        HashMap map = new HashMap();
        EnumC3337cL1 enumC3337cL1 = EnumC3337cL1.O;
        Set setEmptySet = Collections.emptySet();
        if (setEmptySet == null) {
            throw new NullPointerException("Null flags");
        }
        Long l = 30000L;
        Long l2 = 86400000L;
        map.put(enumC3337cL1, new C7201qm(l.longValue(), l2.longValue(), setEmptySet));
        EnumC3337cL1 enumC3337cL2 = EnumC3337cL1.Q;
        Set setEmptySet2 = Collections.emptySet();
        if (setEmptySet2 == null) {
            throw new NullPointerException("Null flags");
        }
        Long l3 = 1000L;
        Long l4 = 86400000L;
        map.put(enumC3337cL2, new C7201qm(l3.longValue(), l4.longValue(), setEmptySet2));
        EnumC3337cL1 enumC3337cL3 = EnumC3337cL1.P;
        if (Collections.emptySet() == null) {
            throw new NullPointerException("Null flags");
        }
        Long l5 = 86400000L;
        Long l6 = 86400000L;
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(CZ1.P)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(enumC3337cL3, new C7201qm(l5.longValue(), l6.longValue(), setUnmodifiableSet));
        if (ki2 == null) {
            throw new NullPointerException("missing required property: clock");
        }
        if (map.keySet().size() < EnumC3337cL1.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new C6933pm(ki2, map);
    }

    public boolean k(String str) {
        String strQ = q(str);
        return "1".equals(strQ) || Boolean.parseBoolean(strQ);
    }

    public Integer l(String str) {
        String strQ = q(str);
        if (TextUtils.isEmpty(strQ)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strQ));
        } catch (NumberFormatException unused) {
            x(str);
            return null;
        }
    }

    @Override // defpackage.InterfaceC1108Kq1
    public void m(C8795wi3 c8795wi3) {
        ((CountDownLatch) this.P).countDown();
    }

    public JSONArray n(String str) {
        String strQ = q(str);
        if (TextUtils.isEmpty(strQ)) {
            return null;
        }
        try {
            return new JSONArray(strQ);
        } catch (JSONException unused) {
            x(str);
            return null;
        }
    }

    public String o(Resources resources, String str, String str2) {
        String[] strArr;
        String strQ = q(str2);
        if (!TextUtils.isEmpty(strQ)) {
            return strQ;
        }
        String strQ2 = q(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(strQ2)) {
            return null;
        }
        int identifier = resources.getIdentifier(strQ2, "string", str);
        if (identifier == 0) {
            x(str2.concat("_loc_key"));
            return null;
        }
        JSONArray jSONArrayN = n(str2.concat("_loc_args"));
        if (jSONArrayN == null) {
            strArr = null;
        } else {
            int length = jSONArrayN.length();
            strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = jSONArrayN.optString(i);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException unused) {
            x(str2);
            Arrays.toString(strArr);
            return null;
        }
    }

    @Override // defpackage.InterfaceC1906Si0
    public void p(Throwable th) {
        String.format("An error occurred while attempting to release audio source: 0x%x", Integer.valueOf(((C0142Bj) this.P).hashCode()));
    }

    public String q(String str) {
        Bundle bundle = (Bundle) this.P;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String strReplace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(strReplace)) {
                str = strReplace;
            }
        }
        return bundle.getString(str);
    }

    public Bundle t() {
        Bundle bundle = (Bundle) this.P;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    public String toString() {
        switch (this.O) {
            case 7:
                return AbstractC6079mb1.g(new StringBuilder("<"), (String) this.P, '>');
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ES1
    public void v(Object obj, Object obj2) {
        C2272Vv2 c2272Vv2 = (C2272Vv2) obj2;
        C3127bZ2 c3127bZ2 = (C3127bZ2) ((C4465gZ2) obj).q();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(c3127bZ2.c);
        IY2.c(parcelObtain, (C5636kw2) this.P);
        try {
            c3127bZ2.b.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            c2272Vv2.b(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    public C2659Zo1(int i, byte b) {
        this.O = i;
        switch (i) {
            case 4:
                this.P = AbstractC7296r73.a;
                break;
            default:
                this.P = Build.VERSION.SDK_INT >= 28 ? new C7057qE0(7) : new C7324rE0();
                break;
        }
    }

    public C2659Zo1(GY gy) {
        this.O = 6;
        this.P = new C6361ne0(AbstractC5588kk2.a, gy);
    }

    public C2659Zo1(Bundle bundle) {
        this.O = 0;
        this.P = new Bundle(bundle);
    }

    public C2659Zo1(ThreadFactoryC5203jJ2 threadFactoryC5203jJ2) {
        this.O = 8;
        this.P = new ThreadPoolExecutor(0, Reader.READ_DONE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactoryC5203jJ2);
    }

    public C2659Zo1(int i) {
        this.O = 9;
        this.P = new C9369ys0(i);
    }

    @Override // defpackage.InterfaceC0534Fd
    public InterfaceC7165qe0 get(int i) {
        return (InterfaceC7165qe0) this.P;
    }
}
