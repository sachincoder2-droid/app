package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.AbstractC3167bh3;
import defpackage.AbstractC8329v0;
import defpackage.F2;
import defpackage.Je3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractC8329v0 implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new F2(14);
    public final int O;
    public final String P;
    public final String Q;
    public final String R;
    public final String S;
    public final Uri T;
    public String U;
    public final long V;
    public final String W;
    public final List X;
    public final String Y;
    public final String Z;
    public final HashSet a0 = new HashSet();

    public GoogleSignInAccount(int i, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, ArrayList arrayList, String str7, String str8) {
        this.O = i;
        this.P = str;
        this.Q = str2;
        this.R = str3;
        this.S = str4;
        this.T = uri;
        this.U = str5;
        this.V = j;
        this.W = str6;
        this.X = arrayList;
        this.Y = str7;
        this.Z = str8;
    }

    public static GoogleSignInAccount a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(1, jSONArray.getString(i)));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        Je3.e(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.U = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (googleSignInAccount.W.equals(this.W)) {
            HashSet hashSet = new HashSet(googleSignInAccount.X);
            hashSet.addAll(googleSignInAccount.a0);
            HashSet hashSet2 = new HashSet(this.X);
            hashSet2.addAll(this.a0);
            if (hashSet.equals(hashSet2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.W.hashCode() + 527;
        HashSet hashSet = new HashSet(this.X);
        hashSet.addAll(this.a0);
        return (iHashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = AbstractC3167bh3.i(parcel, 20293);
        AbstractC3167bh3.m(parcel, 1, 4);
        parcel.writeInt(this.O);
        AbstractC3167bh3.e(parcel, 2, this.P);
        AbstractC3167bh3.e(parcel, 3, this.Q);
        AbstractC3167bh3.e(parcel, 4, this.R);
        AbstractC3167bh3.e(parcel, 5, this.S);
        AbstractC3167bh3.d(parcel, 6, this.T, i);
        AbstractC3167bh3.e(parcel, 7, this.U);
        AbstractC3167bh3.m(parcel, 8, 8);
        parcel.writeLong(this.V);
        AbstractC3167bh3.e(parcel, 9, this.W);
        AbstractC3167bh3.h(parcel, 10, this.X);
        AbstractC3167bh3.e(parcel, 11, this.Y);
        AbstractC3167bh3.e(parcel, 12, this.Z);
        AbstractC3167bh3.k(parcel, i2);
    }
}
