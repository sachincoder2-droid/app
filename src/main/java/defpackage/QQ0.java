package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class QQ0 implements InterfaceC3035bC2 {
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public final Context a;
    public final List b = AbstractC6820pM.i("get_location", "navigate_to", "search_nearby", "show_on_map");

    public QQ0(Context context) {
        this.a = context;
    }

    public static Location g(QQ0 qq0) {
        Object nu1;
        qq0.getClass();
        try {
            SharedPreferences sharedPreferences = qq0.a.getSharedPreferences("maya_location", 0);
            long j = sharedPreferences.getLong("fix_ts", 0L);
            if (j > 0 && System.currentTimeMillis() - j <= 86400000 && sharedPreferences.contains("fix_lat") && sharedPreferences.contains("fix_lon")) {
                Location location = new Location("cached");
                location.setLatitude(sharedPreferences.getFloat("fix_lat", 0.0f));
                location.setLongitude(sharedPreferences.getFloat("fix_lon", 0.0f));
                location.setTime(j);
                nu1 = location;
                return (Location) (nu1 instanceof NU1 ? null : nu1);
            }
            return null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        JSONObject jSONObjectR;
        JSONObject jSONObject2;
        int iHashCode = str.hashCode();
        Context context = this.a;
        switch (iHashCode) {
            case -22011266:
                if (str.equals("get_location")) {
                    return i(interfaceC4174fU);
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 419370622:
                if (str.equals("show_on_map")) {
                    String string = jSONObject.getString("place");
                    try {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + Uri.encode(string))).addFlags(268435456));
                        jSONObject2 = new JSONObject();
                        jSONObject2.put("success", true);
                        jSONObject2.put("message", "'" + string + "' map pe dikha diya 🗺️");
                        return jSONObject2;
                    } catch (Exception unused) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Map app nahi mila.", false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR.put("_reason", "not_found");
                        }
                        return jSONObjectR;
                    }
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 1310823670:
                if (str.equals("search_nearby")) {
                    String string2 = jSONObject.getString("query");
                    try {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + Uri.encode(string2))).addFlags(268435456));
                        jSONObject2 = new JSONObject();
                        jSONObject2.put("success", true);
                        jSONObject2.put("message", "Aas-paas '" + string2 + "' dhoondh raha map khol diya.");
                        return jSONObject2;
                    } catch (Exception unused2) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Map app nahi mila.", false);
                        return jSONObjectR;
                    }
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 1907960841:
                if (str.equals("navigate_to")) {
                    String string3 = jSONObject.getString("destination");
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("google.navigation:q=" + Uri.encode(string3)));
                    intent.setPackage("com.google.android.apps.maps");
                    intent.addFlags(268435456);
                    try {
                        context.startActivity(intent);
                        String strConcat = string3.concat(" ke liye navigation chalu kar diya 🧭");
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("success", true);
                        jSONObject3.put("message", strConcat);
                        return jSONObject3;
                    } catch (Exception unused3) {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + Uri.encode(string3))).addFlags(268435456));
                        return AbstractC0094Ax.r("success", "message", "Map khol diya " + string3 + " ke liye.", true);
                    }
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            default:
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("get_location"), C7854tC2.a("navigate_to"), C7854tC2.a("search_nearby"), C7854tC2.a("show_on_map"));
    }

    public final String d() {
        Location locationK = k();
        if (locationK == null) {
            return null;
        }
        m(locationK);
        String strN = n(locationK);
        if (strN == null) {
            return null;
        }
        l(strN);
        return strN;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, InterfaceC4174fU interfaceC4174fU) {
        HQ0 hq0;
        C5911ly1 c5911ly1;
        if (interfaceC4174fU instanceof HQ0) {
            hq0 = (HQ0) interfaceC4174fU;
            int i = hq0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                hq0.U = i - Integer.MIN_VALUE;
            } else {
                hq0 = new HQ0(this, interfaceC4174fU);
            }
        } else {
            hq0 = new HQ0(this, interfaceC4174fU);
        }
        Object obj = hq0.S;
        XU xu = XU.O;
        int i2 = hq0.U;
        if (i2 == 0) {
            Gg3.i(obj);
            C5911ly1 c5911ly1F = f();
            if (c5911ly1F != null && ((Number) c5911ly1F.P).longValue() >= System.currentTimeMillis() - 1800000) {
                return c5911ly1F.O;
            }
            if (!j()) {
                if (c5911ly1F != null) {
                    return (String) c5911ly1F.O;
                }
                return null;
            }
            if (!c.compareAndSet(false, true)) {
                if (c5911ly1F != null) {
                    return (String) c5911ly1F.O;
                }
                return null;
            }
            try {
                JQ0 jq0 = new JQ0(this, null);
                hq0.R = c5911ly1F;
                hq0.U = 1;
                Object objQ = AbstractC6885pb3.q(j, jq0, hq0);
                if (objQ == xu) {
                    return xu;
                }
                obj = objQ;
                c5911ly1 = c5911ly1F;
            } catch (Exception unused) {
                c5911ly1 = c5911ly1F;
                if (c5911ly1 != null) {
                    return (String) c5911ly1.O;
                }
                return null;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5911ly1 = hq0.R;
            try {
                Gg3.i(obj);
            } catch (Exception unused2) {
                if (c5911ly1 != null) {
                    return (String) c5911ly1.O;
                }
                return null;
            }
        }
        String str = (String) obj;
        if (str != null) {
            return str;
        }
        if (c5911ly1 != null) {
            return (String) c5911ly1.O;
        }
        return null;
    }

    public final C5911ly1 f() {
        Object nu1;
        try {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences("maya_location", 0);
            String string = sharedPreferences.getString("area", null);
            if (string != null) {
                if (!(!AbstractC8011tn2.o(string))) {
                    string = null;
                }
                if (string != null) {
                    nu1 = new C5911ly1(string, Long.valueOf(sharedPreferences.getLong("area_ts", 0L)));
                }
                return (C5911ly1) (nu1 instanceof NU1 ? null : nu1);
            }
            return null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(long j, InterfaceC4174fU interfaceC4174fU) {
        KQ0 kq0;
        Object next;
        Object nu1;
        if (interfaceC4174fU instanceof KQ0) {
            kq0 = (KQ0) interfaceC4174fU;
            int i = kq0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                kq0.T = i - Integer.MIN_VALUE;
            } else {
                kq0 = new KQ0(this, interfaceC4174fU);
            }
        } else {
            kq0 = new KQ0(this, interfaceC4174fU);
        }
        Object objQ = kq0.R;
        XU xu = XU.O;
        int i2 = kq0.T;
        try {
            if (i2 == 0) {
                Gg3.i(objQ);
                Location locationK = k();
                if (locationK != null) {
                    m(locationK);
                    return locationK;
                }
                if (!j()) {
                    return null;
                }
                LocationManager locationManager = (LocationManager) this.a.getSystemService("location");
                Iterator it = AbstractC6820pM.i("network", "gps").iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    try {
                        nu1 = Boolean.valueOf(locationManager.isProviderEnabled((String) next));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Object obj = Boolean.FALSE;
                    if (nu1 instanceof NU1) {
                        nu1 = obj;
                    }
                } while (!((Boolean) nu1).booleanValue());
                String str = (String) next;
                if (str == null) {
                    return null;
                }
                MQ0 mq0 = new MQ0(locationManager, str, this, null);
                kq0.T = 1;
                objQ = AbstractC6885pb3.q(j, mq0, kq0);
                if (objQ == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objQ);
            }
            return (Location) objQ;
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:63:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0114  */
    /* JADX WARN: Code duplicated, block: B:66:0x011a  */
    /* JADX WARN: Code duplicated, block: B:68:0x011d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0153  */
    /* JADX WARN: Code duplicated, block: B:71:0x0160  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        NQ0 nq0;
        QQ0 qq0;
        Location location;
        Location location2;
        QQ0 qq1;
        JSONObject jSONObjectR;
        Object nu1;
        String str;
        C5911ly1 c5911ly1F;
        if (interfaceC4174fU instanceof NQ0) {
            nq0 = (NQ0) interfaceC4174fU;
            int i = nq0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                nq0.W = i - Integer.MIN_VALUE;
            } else {
                nq0 = new NQ0(this, interfaceC4174fU);
            }
        } else {
            nq0 = new NQ0(this, interfaceC4174fU);
        }
        Object objH = nq0.U;
        XU xu = XU.O;
        int i2 = nq0.W;
        String strJ = null;
        if (i2 != 0) {
            if (i2 == 1) {
                qq0 = nq0.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                location = nq0.T;
                location2 = nq0.S;
                qq1 = nq0.R;
                Gg3.i(objH);
            }
            str = (String) objH;
            if (str == null) {
                c5911ly1F = qq1.f();
                if (c5911ly1F != null) {
                    strJ = (String) c5911ly1F.O;
                }
            } else {
                strJ = str;
            }
            if (strJ == null) {
                strJ = AbstractC1258Mc0.j("lat ", String.format("%.4f", Arrays.copyOf(new Object[]{new Double(location.getLatitude())}, 1)), ", lng ", String.format("%.4f", Arrays.copyOf(new Object[]{new Double(location.getLongitude())}, 1)));
            }
            if (location2 != null) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Tum yahan ho: ", strJ, "."), true);
            }
            StringBuilder sbL = AbstractC0094Ax.l("Abhi fresh fix nahi mila; last dekhi location (", AbstractC9316yf3.c((System.currentTimeMillis() - location.getTime()) / 60000, 1L), " min pehle): ", strJ);
            sbL.append(". Agar ghoom rahe ho to ye purani ho sakti hai.");
            return AbstractC0094Ax.r("success", "message", sbL.toString(), true);
        }
        Gg3.i(objH);
        if (!j()) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Location permission OFF hai — Permissions screen se 'Location' allow karo.", false);
            if (!AbstractC8011tn2.o("needs_permission")) {
                jSONObjectR2.put("_reason", "needs_permission");
            }
            return jSONObjectR2;
        }
        nq0.R = this;
        nq0.W = 1;
        objH = h(6000L, nq0);
        if (objH == xu) {
            return xu;
        }
        qq0 = this;
        Location location3 = (Location) objH;
        Location locationG = location3 == null ? g(qq0) : location3;
        if (locationG == null) {
            LocationManager locationManager = (LocationManager) qq0.a.getSystemService("location");
            List listI = AbstractC6820pM.i("gps", "network");
            if (listI.isEmpty()) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Phone ki Location service band hai — quick settings se Location on karo, phir dobara bolo.", false);
                if (!AbstractC8011tn2.o("blocked_by_os")) {
                    jSONObjectR.put("_reason", "blocked_by_os");
                }
            } else {
                Iterator it = listI.iterator();
                while (it.hasNext()) {
                    try {
                        nu1 = Boolean.valueOf(locationManager.isProviderEnabled((String) it.next()));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    Object obj = Boolean.FALSE;
                    if (nu1 instanceof NU1) {
                        nu1 = obj;
                    }
                    if (((Boolean) nu1).booleanValue()) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Location on hai par abhi koi fix nahi mila (andar ho to network fix bhi nahi aata), aur pehle ki koi location bhi yaad nahi. Khule me ya thodi der baad dobara try karo.", false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR.put("_reason", "not_found");
                        }
                    }
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Phone ki Location service band hai — quick settings se Location on karo, phir dobara bolo.", false);
                if (!AbstractC8011tn2.o("blocked_by_os")) {
                    jSONObjectR.put("_reason", "blocked_by_os");
                }
            }
            return jSONObjectR;
        }
        PQ0 pq0 = new PQ0(qq0, locationG, null);
        nq0.R = qq0;
        nq0.S = location3;
        nq0.T = locationG;
        nq0.W = 2;
        Object objQ = AbstractC6885pb3.q(4000L, pq0, nq0);
        if (objQ == xu) {
            return xu;
        }
        location = locationG;
        QQ0 qq2 = qq0;
        location2 = location3;
        objH = objQ;
        qq1 = qq2;
        str = (String) objH;
        if (str == null) {
            c5911ly1F = qq1.f();
            if (c5911ly1F != null) {
                strJ = (String) c5911ly1F.O;
            }
        } else {
            strJ = str;
        }
        if (strJ == null) {
            strJ = AbstractC1258Mc0.j("lat ", String.format("%.4f", Arrays.copyOf(new Object[]{new Double(location.getLatitude())}, 1)), ", lng ", String.format("%.4f", Arrays.copyOf(new Object[]{new Double(location.getLongitude())}, 1)));
        }
        if (location2 != null) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Tum yahan ho: ", strJ, "."), true);
        }
        StringBuilder sbL2 = AbstractC0094Ax.l("Abhi fresh fix nahi mila; last dekhi location (", AbstractC9316yf3.c((System.currentTimeMillis() - location.getTime()) / 60000, 1L), " min pehle): ", strJ);
        sbL2.append(". Agar ghoom rahe ho to ye purani ho sakti hai.");
        return AbstractC0094Ax.r("success", "message", sbL2.toString(), true);
    }

    public final boolean j() {
        Context context = this.a;
        return AbstractC4986iW.d(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || AbstractC4986iW.d(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final Location k() {
        Object next;
        if (!j()) {
            return null;
        }
        LocationManager locationManager = (LocationManager) this.a.getSystemService("location");
        try {
            List<String> listI = AbstractC6820pM.i("gps", "network", "passive");
            ArrayList arrayList = new ArrayList();
            for (String str : listI) {
                Location lastKnownLocation = locationManager.isProviderEnabled(str) ? locationManager.getLastKnownLocation(str) : null;
                if (lastKnownLocation != null) {
                    arrayList.add(lastKnownLocation);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    long time = ((Location) next).getTime();
                    do {
                        Object next2 = it.next();
                        long time2 = ((Location) next2).getTime();
                        if (time < time2) {
                            next = next2;
                            time = time2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            return (Location) next;
        } catch (SecurityException unused) {
            return null;
        }
    }

    public final void l(String str) {
        try {
            this.a.getSharedPreferences("maya_location", 0).edit().putString("area", AbstractC5868ln2.p0(96, str)).putLong("area_ts", System.currentTimeMillis()).apply();
        } catch (Throwable unused) {
        }
    }

    public final void m(Location location) {
        try {
            this.a.getSharedPreferences("maya_location", 0).edit().putFloat("fix_lat", (float) location.getLatitude()).putFloat("fix_lon", (float) location.getLongitude()).putLong("fix_ts", location.getTime() > 0 ? location.getTime() : System.currentTimeMillis()).apply();
        } catch (Throwable unused) {
        }
    }

    public final String n(Location location) {
        Address address;
        Context context = this.a;
        try {
            List<Address> fromLocation = new Geocoder(context, Locale.getDefault()).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
            if (fromLocation == null || (address = (Address) AbstractC6552oM.K(fromLocation)) == null) {
                return null;
            }
            String strQ = AbstractC6552oM.Q(AbstractC6552oM.C(AbstractC0450Ei.A(new String[]{address.getSubLocality(), address.getLocality(), address.getAdminArea()})), ", ", null, null, null, 62);
            if (AbstractC8011tn2.o(strQ)) {
                strQ = address.getAddressLine(0);
            }
            if (strQ == null) {
                return null;
            }
            String string = AbstractC5868ln2.s0(strQ).toString();
            if (string == null) {
                string = "";
            }
            if (string.length() != 0) {
                try {
                    context.getSharedPreferences("maya_ops_place", 0).edit().putString("area", AbstractC5868ln2.p0(96, string)).apply();
                } catch (Throwable unused) {
                }
            }
            return strQ;
        } catch (Exception unused2) {
            return null;
        }
    }
}
