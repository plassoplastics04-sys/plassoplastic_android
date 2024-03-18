package com.ripenapp.plasso.utils;

/**
 * Created by Karan Juneja on 11/24/2017.
 */

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.DownloadManager;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.ParseException;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.DatePicker;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.ripenapp.plasso.R;
import com.ripenapp.plasso.activity.buyerActivity.BuyerDashboardActivity;
import com.ripenapp.plasso.activity.commonActivity.SelectUserActivity;
import com.ripenapp.plasso.activity.sellerActivity.SellerDashboardActivity;
import com.ripenapp.plasso.activity.sellerActivity.SellerItemDetailsActivity;
import com.ripenapp.plasso.preferences.PrefEntity;
import com.ripenapp.plasso.preferences.Preferences;

import org.joda.time.DateTime;
import org.joda.time.format.DateTimeFormat;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class CommonUtils {

    public static int IMAGE_ADAPTER_REQUEST_CODE = 1, IMAGE_ADAPTER_REQUEST_CODE_CAMERA = 2;
    public static String cameraPhotoPath;

    /**
     * Uses static final constants to detect if the device's platform version is
     * Gingerbread or later.
     * Gingerbread or later
     */
    public static boolean hasGingerbread() {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.GINGERBREAD;
    }

    /**
     * Uses static final constants to detect if the device's platform version is
     * Honeycomb or later.
     */
    public static boolean hasHoneycomb() {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB;
    }

    // public static boolean hasKitKat() {
    // return Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT;
    // }

    /**
     * Uses static final constants to detect if the device's platform version is
     * Honeycomb MR1 or later.
     */
    public static boolean hasHoneycombMR1() {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB_MR1;
    }

    /**
     * Uses static final constants to detect idiaf the device's platform version is
     * ICS or later.
     */
    public static boolean hasICS() {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.ICE_CREAM_SANDWICH;
    }

    /**
     * This Method is Checked that network is Available or Not If available
     * Result Will be True If not available Result Will be False
     */
    public static boolean isNetworkAvailable(Context mContext) {

        /* getting systems Service connectivity manager */
        ConnectivityManager mConnectivityManager = (ConnectivityManager) mContext.getSystemService(Context.CONNECTIVITY_SERVICE);

        if (mConnectivityManager != null) {
            NetworkInfo[] mNetworkInfos = mConnectivityManager.getAllNetworkInfo();
            if (mNetworkInfos != null) {
                for (NetworkInfo mNetworkInfo : mNetworkInfos) {
                    if (mNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean verifyPAN(String panNumber) {
        Pattern pattern = Pattern.compile("[A-Z]{5}[0-9]{4}[A-Z]{1}");
        boolean status = false;
        Matcher matcher = pattern.matcher(panNumber);
        if (matcher.matches()) {
            status = true;
        }
        return status;
    }

    public static boolean verifyGSTN(String panNumber) {
        Pattern pattern = Pattern.compile("[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[1-9A-Z]{1}Z[0-9A-Z]{1}");
        boolean status = false;
        Matcher matcher = pattern.matcher(panNumber);
        if (matcher.matches()) {
            status = true;
        }
        return status;
    }

    public static void log(String tag, String msg) {
        if (Constant.isDebug) {
            Log.d(tag, msg);
        }
    }


    public static Bitmap getBitmapFromURL(String imgUrl) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();

        StrictMode.setThreadPolicy(policy);
        try {
            URL url = new URL(imgUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();
            InputStream input = connection.getInputStream();
            Bitmap myBitmap = BitmapFactory.decodeStream(input);
            return myBitmap;
        } catch (IOException e) {
            // Log exception
            return null;
        }
    }

    public static String formatedNumber(String num) {
        String temp = "";
        //Removing extra '0's
        while (num.substring(0, 1).equals("0") && num.length() > 1) {
            num = num.substring(1);
        }
        //Returning if it is 3 or less than 3 digits number.
        if (num.length() <= 3) {
            return num;

        }
        //If it is an odd number then ',' will start after first digit(Ex: 1,23,456.00)
        else if (num.length() % 2 != 0) {
            temp = num.substring(0, 2);
            num = num.substring(2);
        }
        //If it is an even number then ',' will start after first 2 digits(Ex: 12,34,567.00)
        else {
            temp = num.substring(0, 1);
            num = num.substring(1);
        }
        while (num.length() > 3) {
            temp += "," + num.substring(0, 2);
            num = num.substring(2);

        }
        return temp + "," + num;
    }


    /*
        public static String numberConversion(final Context context, String number) {
            String result="",sign ="";
            double value;
            if(Double.parseDouble(number)>1000 && Double.parseDouble(number)<100000) {
                result = String.valueOf(Double.parseDouble(number)/1000);
                sign =context.getString(R.string.thousand);
            } else if(Double.parseDouble(number)>=100000 && Double.parseDouble(number)<1000000){
                result = String.valueOf(Double.parseDouble(number)/100000);
                sign =context.getString(R.string.lakh);
            }else if(Double.parseDouble(number)>=1000000 && Double.parseDouble(number)<1000000000) {
                result = String.valueOf(Double.parseDouble(number)/1000000);
                sign =context.getString(R.string.million);
            }else if(Double.parseDouble(number)>=1000000000) {
                result = String.valueOf(Double.parseDouble(number)/1000000000);
                sign =context.getString(R.string.billion);
            }else {
                result = number;
                sign ="";
            }
            value = Double.parseDouble(result);
            DecimalFormat dec = new DecimalFormat("#0.00");
            return dec.format(value)+sign;
        }
    */
    public static boolean requestMultiplePermissions(final Context context, String[] permissions) {
        final boolean[] isAlllowed = new boolean[1];
        Dexter.withContext(context)
                .withPermissions(permissions)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        isAlllowed[0] = true;
                        // check if all permissions are granted
                        if (!report.areAllPermissionsGranted()) {
                            // Toast.makeText(context, "Please allow All Permissions", Toast.LENGTH_LONG).show();
                            //requestMultiplePermissions(context, permissions);
                            /*isAlllowed[0] = false;*/
                            Intent intent = new Intent();
                            intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                            Uri uri = Uri.fromParts("package", "com.ripenapp.plasso", null);
                            intent.setData(uri);
                            CommonUtils.showDialog(context, "Please allow permission", intent);
                        }

                        // check for permanent denial of any permission
                        if (report.isAnyPermissionPermanentlyDenied()) {


                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).withErrorListener(new PermissionRequestErrorListener() {
            @Override
            public void onError(DexterError error) {
                Toast.makeText(context.getApplicationContext(), "Some Error! ", Toast.LENGTH_SHORT).show();
            }
        }).onSameThread().check();

        return isAlllowed[0];
    }


    public static String getParamsToUrl(String Url,
                                        LinkedHashMap<String, String> ParamsLinked) {
        // Using StringBuffer append for better performance.
        StringBuilder combinedParams = new StringBuilder();
        if (!ParamsLinked.isEmpty()) {

            for (Map.Entry<String, String> entry : ParamsLinked.entrySet()) {
                try {
                    combinedParams.append(combinedParams.length() > 1 ? "&" : "").append(entry.getKey()).append("=").append(URLEncoder.encode(entry.getValue(), "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
        }
        return Url + combinedParams.toString();
    }

    public static boolean isInternetReachable() {
        try {
            // make a URL to a known source
            URL url = new URL("http://www.google.com");

            // open a connection to that source
            HttpURLConnection urlConnect = (HttpURLConnection) url
                    .openConnection();

            // trying to retrieve data from the source. If there
            // is no connection, this line will fail
            urlConnect.setConnectTimeout(5 * 1000);
            urlConnect.getContent();

        } catch (UnknownHostException e) {

            e.printStackTrace();
            return false;
        } catch (IOException e) {

            e.printStackTrace();
            return false;
        }
        return true;
    }


    public static int getStatusBarHeight(Context Con) {
        int result = 0;
        int resourceId = Con.getResources().getIdentifier("status_bar_height",
                "dimen", "android");
        if (resourceId > 0) {
            result = Con.getResources().getDimensionPixelSize(resourceId);
        }
        return result;
    }

    // Calculate ActionBar height

    public static int getActionBarBarHeight(Context Con) {
        int result = 0;
        TypedValue tv = new TypedValue();
        if (Con.getTheme().resolveAttribute(android.R.attr.actionBarSize, tv,
                true)) {
            result = TypedValue.complexToDimensionPixelSize(tv.data, Con
                    .getResources().getDisplayMetrics());
        }

        return result;
    }

    // getHeight of NavigationBar bar
    public static int getNavigationBarHeight(Context Con) {
        int result = 0;

        Resources resources = Con.getResources();
        int resourceId = resources.getIdentifier("navigation_bar_height",
                "dimen", "android");
        if (resourceId > 0) {
            result = resources.getDimensionPixelSize(resourceId);
        }
        return result;

    }


    /**
     * this method is for getting Display Dimensions Weather this method is
     * Deprecated or not
     **/
    @SuppressLint("NewApi")
    public static Point getDisplaySize(final Display display) {
        final Point point = new Point();
        try {
            display.getSize(point);
        } catch (NoSuchMethodError ignore) { // Older device
            point.x = display.getWidth();
            point.y = display.getHeight();
        }
        return point;
    }

    public static String getDateDifference(Date thenDate) {
        Calendar now = Calendar.getInstance();
        Calendar then = Calendar.getInstance();
        now.setTime(new Date());
        then.setTime(thenDate);

        // Get the represented date in milliseconds
        long nowMs = now.getTimeInMillis();
        long thenMs = then.getTimeInMillis();

        // Calculate difference in milliseconds
        long diff = nowMs - thenMs;

        // Calculate difference in seconds
        long diffMinutes = diff / (60 * 1000);
        long diffHours = diff / (60 * 60 * 1000);
        long diffDays = diff / (24 * 60 * 60 * 1000);


        if (diffMinutes < 60) {
            if (diffMinutes == 1)
                return diffMinutes + " minute ago";
            else
                return diffMinutes + " minutes ago";
        } else if (diffHours < 24) {
            if (diffHours == 1)
                return diffHours + " hour ago";
            else
                return diffHours + " hours ago";
        } else if (diffDays < 30) {
            if (diffDays == 1)
                return diffDays + " day ago";
            else
                return diffDays + " days ago";
        } else if ((diffDays / 30) >= 2 && (diffDays / 30) < 12) {
            return String.format("%d months ago", (diffDays / 30));
        } else if ((diffDays / 365) > 1) {
            return String.format("%d years ago", (diffDays / 365));
        } else {
            return "a long time ago..";
        }
    }

    public static long CalculateTimeDifferenceInTermsofMinute(String StartDate,
                                                              String StopDate) {
        long diffMinutes = 0;

        // HH converts hour in 24 hours format (0-23), day calculation
        SimpleDateFormat format = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");

        Date d1 = null;
        Date d2 = null;

        try {
            d1 = format.parse(StartDate);
            d2 = format.parse(StopDate);

            // in milliseconds
            long diff = d2.getTime() - d1.getTime();

            // long diffSeconds = diff / 1000 % 60;
            diffMinutes = diff / (60 * 1000) % 60;
            // long diffHours = diff / (60 * 60 * 1000) % 24;
            // long diffDays = diff / (24 * 60 * 60 * 1000);

            // System.out.println(diffDays + " days, ");
            // System.out.println(diffHours + " hours, ");
            System.out.println(diffMinutes + " minutes, ");
            // System.out.println(diffSeconds + " seconds.");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return diffMinutes;
    }

    /**
     * @param view EditText
     * @return true/false
     * @category EditText Validation
     */
    public static boolean isEditValid(String view) {
        boolean isValid = false;

        if (view.length() > 0) {
            isValid = true;
        }

        return isValid;
    }

    /*
     * isNameValid function is check wheather given text contains any numeric
     * value or special character if it contains numeric value or special
     * character it will return false
     */

    public static boolean isNameValid(String name) {
        boolean isValid = true;

        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (!(Character.isSpaceChar(c) || Character.isLetter(c))) {
                isValid = false;
            }

        }
        return isValid;
    }

    /**
     * @param email as a String
     * @return true/false
     * @category Email Validation
     */
    public static boolean isEmailValid(String email) {
        boolean isValid = false;
        String expression = "^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
        Pattern pattern = Pattern.compile(expression, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(email);
        if (matcher.matches()) {
            isValid = true;
        }
        return isValid;
    }

    public static boolean isValidPassword(final String password) {
        Pattern pattern;
        Matcher matcher;
        final String PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{6,}$";
        pattern = Pattern.compile(PASSWORD_PATTERN);
        matcher = pattern.matcher(password);
        return matcher.matches();
    }

    public static boolean isMobileValid(String number) {
        Pattern p = Pattern.compile("[6-9][0-9]{9}");
        Matcher m = p.matcher(number);
        return (m.find() && m.group().equals(number));
    }


    public static boolean isNumeric(String str) {
        try {
            double d = Double.parseDouble(str);

        } catch (NumberFormatException nfe) {
            return false;
        }
        return true;
    }


    public static String MillisecondsToDate(long millis) {
        String returnTime;
        // SimpleDateFormat formatter = new
        // SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        DateFormat df = new SimpleDateFormat("hh:mm a");
        // formatter.setTimeZone(TimeZone.getTimeZone("GMT"));
        Calendar c = Calendar.getInstance();
        c.setTimeInMillis(millis);
        returnTime = df.format(c.getTime());
        return returnTime;
    }

    public static void CopyRAWtoSDCard(Context mContext, int id, String path)
            throws IOException {
        InputStream in = mContext.getResources().openRawResource(id);
        FileOutputStream out = new FileOutputStream(path);
        byte[] buff = new byte[1024];
        int read = 0;
        try {
            while ((read = in.read(buff)) > 0) {
                out.write(buff, 0, read);
            }
        } finally {
            in.close();
            out.close();
        }
    }

    /**
     * Compare start Date is before start Date
     *
     * @param startDate
     * @param endDate
     * @return
     */

    public static boolean isDateBefore(String startDate, String endDate) {
        try {
            String myFormatString = "yyyy-MM-dd"; // for example
            SimpleDateFormat df = new SimpleDateFormat(myFormatString);
            Date date1 = df.parse(endDate);
            Date startingDate = df.parse(startDate);

            return startingDate.before(date1);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Return date in specified format.
     *
     * @param milliSeconds Date in milliseconds
     * @param dateFormat   Date format
     * @return String representing date in specified format
     */
    public static String MillisecondsToHeaderDate(long milliSeconds,
                                                  String dateFormat) {
        SimpleDateFormat formatter = new SimpleDateFormat(dateFormat);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(milliSeconds);
        return formatter.format(calendar.getTime());
    }

    public static void closeKeyboard(Context c, IBinder windowToken) {
        InputMethodManager mgr = (InputMethodManager) c.getSystemService(Context.INPUT_METHOD_SERVICE);
        mgr.hideSoftInputFromWindow(windowToken, 0);
    }

    public static void hideKeyboard(Context context, View view) {
        @SuppressLint("WrongConstant") InputMethodManager imm = (InputMethodManager) context.getSystemService("input_method");
        if (imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }

    }

    public static void openKeyboard(Context context, View view) {
        @SuppressLint("WrongConstant") InputMethodManager imm = (InputMethodManager) context.getSystemService("input_method");
        if (imm != null) {
            imm.showSoftInputFromInputMethod(view.getWindowToken(), 0);
        }

    }

    public static String Base64Decoder(String base64string) {
        byte[] data = Base64.decode(base64string, Base64.DEFAULT);
        String text = "";
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            text = new String(data, StandardCharsets.UTF_8);
        }
        return text.trim();

    }


    public static void displayNetworkAlert(final Context context, final boolean isFinish) {

        new AlertDialog.Builder(context)
                .setMessage("Please Check Your Internet Connection and Try Again")
                .setTitle("Network Error")
                .setCancelable(false)
                .setNeutralButton(android.R.string.ok,
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int whichButton) {
                                if (isFinish) {
                                    dialog.dismiss();
                                    ((Activity) context).finish();
                                } else {
                                    dialog.dismiss();
                                }
                            }
                        }).show();
    }

    public static String getDate(String timestamp) {
        Date oneWayTripDate;
        String formatedDate = "";
        if (!TextUtils.isEmpty(timestamp)) {
            try {
                String[] time = timestamp.split(" ");
                SimpleDateFormat input = new SimpleDateFormat("yyyy-MM-dd");
                SimpleDateFormat output = new SimpleDateFormat("dd-MM-yyyy");
                oneWayTripDate = input.parse(time[0]);
                formatedDate = output.format(oneWayTripDate);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return formatedDate;
    }

    public static int getExpireDays(String date) {
        SimpleDateFormat dfDate = new SimpleDateFormat("MMM dd, yyyy");
        Date d = null;
        Date d1 = null;
        int diffInDays;

        Calendar cal = Calendar.getInstance();
        try {
            d = dfDate.parse(date);
            d1 = dfDate.parse(dfDate.format(cal.getTime()));// Returns
            // 15/10/2012
        } catch (java.text.ParseException e) {
            e.printStackTrace();
        }

        diffInDays = (int) ((d.getTime() - d1.getTime()) / (1000 * 60 * 60 * 24));

        return diffInDays;

    }

    public static double roundTwoDecimals(double d) {
        return d;
    }

    public static int timeDiff(String time) {
        int min = 0;
        try {

        } catch (Exception e) {

        }
        return 10;
    }

    public static String getRelativeDate(String date) {

        Calendar future = Calendar.getInstance();
        String relativeDate = "";

//		Log.e("days---",""+getDateDifference(new Date(date)));

        //19 May 2015 10:13:28
        SimpleDateFormat myFormat = new SimpleDateFormat("dd MMM yyyy HH:MM:SS");
        String inputString1 = "23 01 1997";
        String inputString2 = "27 04 1997";

        try {
            Date date1 = myFormat.parse(inputString1);
            Date date2 = myFormat.parse(inputString2);
            long diff = date2.getTime() - date1.getTime();
            System.out.println("Days: " + TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS));
        } catch (Exception e) {
            e.printStackTrace();
        }

        long days = getDateDiff(future.getTime(), Calendar.getInstance().getTime(), TimeUnit.DAYS);

//		Log.e("days---",""+date.substring(5));

        if (days < 7) {
            CharSequence relativeTime = DateUtils.getRelativeTimeSpanString(future.getTimeInMillis(), System.currentTimeMillis(),
                    DateUtils.SECOND_IN_MILLIS,
                    DateUtils.FORMAT_ABBREV_ALL);

//      Timber.d("relativeTime - " + relativeTime);

            if (relativeTime.toString().equals("0 minutes ago")
                    || relativeTime.toString().equals("in 0 minutes")) {
                relativeDate = "Just now";
            } else if (relativeTime.toString().contains("hr. ")) {
                if (relativeTime.toString().equals("1 hr. ago")) {
                    relativeDate = "1 hour ago";
                } else {
                    relativeDate = relativeTime.toString().replace("hr. ", "hours ");
                }
            } else {
                relativeDate = relativeTime.toString();
            }
        } else if (days >= 7 && days < 14) {
            relativeDate = "A week ago";
        } else if (days >= 14 && days < 21) {
            relativeDate = "2 weeks ago";
        } else if (days >= 21 && days < 28) {
            relativeDate = "3 weeks ago";
        } else if ((days / 30) == 1) {
            relativeDate = "1 month ago";
        } else if ((days / 30) >= 2 && (days / 30) < 12) {
            relativeDate = String.format("%d months ago", (days / 30));
        } else if ((days / 365) > 1) {
            relativeDate = String.format("%d years ago", (days / 365));
        }

//        Timber.d("getRelativeDate() : days - " + days);
//        Timber.d("getRelativeDate() : relativeDate - " + relativeDate);

        return relativeDate;
    }

    public static long getDateDiff(Date date1, Date date2, TimeUnit timeUnit) {
        long diffInMillies = date2.getTime() - date1.getTime();
        return timeUnit.convert(diffInMillies, TimeUnit.MILLISECONDS);
    }

   /* public static void copyDatabaseToSdCard(Context mContext) {
        if (Constant.isDebug) {
            try {

                String DB_PATH = "";
                String DATABASE_NAME = "mindworks.db";
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                    DB_PATH = mContext.getApplicationInfo().dataDir + "/databases/" + DATABASE_NAME;
                } else {
                    DB_PATH = "/data/data/" + mContext.getPackageName() + "/databases/" + DATABASE_NAME;
                }

                File f1 = new File(DB_PATH);
                if (f1.exists()) {
                    File f2 = new File(Environment.getExternalStorageDirectory().getAbsoluteFile() + "/mindworks.sqlite");
                    f2.createNewFile();
                    InputStream in = new FileInputStream(f1);
                    OutputStream out = new FileOutputStream(f2);
                    byte[] buf = new byte[1024];
                    int len;
                    while ((len = in.read(buf)) > 0) {
                        out.write(buf, 0, len);
                    }
                    in.close();
                    out.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }*/

    public static String getCurrentTimeStamp() {
        try {

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String currentTimeStamp = dateFormat.format(new Date()); // Find todays date

            return currentTimeStamp;
        } catch (Exception e) {
            e.printStackTrace();

            return null;
        }
    }

    public static void showToast(Context mContext, String message) {
        Toast.makeText(mContext, message, Toast.LENGTH_SHORT).show();
    }


    public static void setGridViewHeightBasedOnChildren(GridView gridView, int columns) {
        ListAdapter listAdapter = gridView.getAdapter();
        if (listAdapter == null) {
            // pre-condition
            return;
        }

        int totalHeight = 0;
        int items = listAdapter.getCount();
        int rows = 0;

        View listItem = listAdapter.getView(0, null, gridView);
        listItem.measure(0, 0);
        totalHeight = listItem.getMeasuredHeight();

        float x = 1;
        if (items > columns) {
            x = items / columns;
            rows = (int) (x + 1);
            totalHeight *= rows;
        }

        ViewGroup.LayoutParams params = gridView.getLayoutParams();
        params.height = totalHeight;
        gridView.setLayoutParams(params);

    }

    public static void getListViewSize(GridView mGridView) {
        ListAdapter myListAdapter = mGridView.getAdapter();
        if (myListAdapter == null) {
            // do nothing return null
            return;
        }
        // set listAdapter in loop for getting final size
        int totalHeight = 0;
        for (int size = 0; size < myListAdapter.getCount(); size++) {
            View listItem = myListAdapter.getView(size, null, mGridView);
            listItem.measure(0, 0);
            totalHeight += listItem.getMeasuredHeight();
        }
        // setting listview item in adapter
        ViewGroup.LayoutParams params = mGridView.getLayoutParams();
        params.height = totalHeight - (myListAdapter.getCount() - 1);//(totalHeight+ (1 * (myListAdapter.getCount() - 1)))/2;
        mGridView.setLayoutParams(params);
        // print height of adapter on log
    }

    public static void cancelToastMessage(final Toast toast) {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                toast.cancel();
            }
        }, 1000);
    }

    public static void customToast(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show();
    }

    public static boolean isServiceRunning(Context context, Class<?> serviceClass) {
        ActivityManager manager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
            if (serviceClass.getName().equals(service.service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    public static String getDeviceType(Context context) {
        if ((context.getResources().getConfiguration().screenLayout
                & Configuration.SCREENLAYOUT_SIZE_MASK)
                >= Configuration.SCREENLAYOUT_SIZE_LARGE) {
            return "Tablet";
        } else {
            return "Mobile";
        }

    }

    public static String getNetworkTypeName(int type) {
        switch (type) {
            case TelephonyManager.NETWORK_TYPE_GPRS:
                return "GPRS";
            case TelephonyManager.NETWORK_TYPE_EDGE:
                return "EDGE";
            case TelephonyManager.NETWORK_TYPE_UMTS:
                return "UMTS";
            case TelephonyManager.NETWORK_TYPE_HSDPA:
                return "HSDPA";
            case TelephonyManager.NETWORK_TYPE_HSUPA:
                return "HSUPA";
            case TelephonyManager.NETWORK_TYPE_HSPA:
                return "HSPA";
            case TelephonyManager.NETWORK_TYPE_CDMA:
                return "CDMA";
            case TelephonyManager.NETWORK_TYPE_EVDO_0:
                return "CDMA - EvDo rev. 0";
            case TelephonyManager.NETWORK_TYPE_EVDO_A:
                return "CDMA - EvDo rev. A";
            case TelephonyManager.NETWORK_TYPE_EVDO_B:
                return "CDMA - EvDo rev. B";
            case TelephonyManager.NETWORK_TYPE_1xRTT:
                return "CDMA - 1xRTT";
            case TelephonyManager.NETWORK_TYPE_LTE:
                return "LTE";
            case TelephonyManager.NETWORK_TYPE_EHRPD:
                return "CDMA - eHRPD";
            case TelephonyManager.NETWORK_TYPE_IDEN:
                return "iDEN";
            case TelephonyManager.NETWORK_TYPE_HSPAP:
                return "HSPA+";
            default:
                return "UNKNOWN";
        }
    }


    public static String convertTimestampToDate(String timeStamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
        String localTime = sdf.format(new Date(Long.parseLong(timeStamp) * 1000));
        Date date = new Date();
        try {
            date = sdf.parse(localTime);//get local date

        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.d("DATE : ", date.toString());
        return "" + sdf.format(date);
    }

    public static String convertDateToTimestamp(String date) {

        String[] timestamp = date.split("-");
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        calendar.set(Integer.parseInt(timestamp[0]), Integer.parseInt(timestamp[1]) - 1, Integer.parseInt(timestamp[2]));
        return String.valueOf(calendar.getTimeInMillis() / 1000);
    }

    public static String getDeviceName() {
        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        if (model.startsWith(manufacturer)) {
            return capitalize(model);
        }
        return capitalize(manufacturer) + " " + model;
    }

    private static String capitalize(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] arr = str.toCharArray();
        boolean capitalizeNext = true;

        StringBuilder phrase = new StringBuilder();
        for (char c : arr) {
            if (capitalizeNext && Character.isLetter(c)) {
                phrase.append(Character.toUpperCase(c));
                capitalizeNext = false;
                continue;
            } else if (Character.isWhitespace(c)) {
                capitalizeNext = true;
            }
            phrase.append(c);
        }

        return phrase.toString();
    }


    public static void datePicker(Context context, final CalenderResponseListener<Object> finalListener) {

        int mYear, mMonth, mDay;
        final Calendar c = Calendar.getInstance();
        c.add(Calendar.DATE, 1);
        mYear = c.get(Calendar.YEAR);
        mMonth = c.get(Calendar.MONTH);
        mDay = c.get(Calendar.DAY_OF_MONTH);


        DatePickerDialog datePickerDialog = new DatePickerDialog(context,
                new DatePickerDialog.OnDateSetListener() {

                    @SuppressLint("SetTextI18n")
                    @Override
                    public void onDateSet(DatePicker view, int year,
                                          int monthOfYear, int dayOfMonth) {
                        String day = "";
                        String month = "";
                        if (dayOfMonth < 10) {
                            day = "0" + dayOfMonth;
                        } else {
                            day = String.valueOf(dayOfMonth);
                        }
                        monthOfYear++;
                        if (monthOfYear < 10) {
                            month = "0" + monthOfYear;
                        } else {
                            month = String.valueOf(monthOfYear);
                        }

                        Calendar calendar = new GregorianCalendar(year, monthOfYear, dayOfMonth);
                        finalListener.onReceiveResponse(month + "-" + day + "-" + year);
                        Timestamp timestamp = new Timestamp(calendar.getTimeInMillis());
                        finalListener.onDateTimeStamp(year + "-" + month + "-" + dayOfMonth);

                    }
                }, mYear, mMonth, mDay);
        c.add(Calendar.YEAR, -18);

//        datePickerDialog.getDatePicker().setMinDate(c.getTimeInMillis());
        datePickerDialog.getDatePicker().setMaxDate(c.getTimeInMillis());
        datePickerDialog.show();
    }

    public static void timePicker(Context context, final CalenderResponseListener<Object> finalListener) {
        // Get Current Time
        int mHour, mMinute;
        final Calendar c = Calendar.getInstance();
        mHour = c.get(Calendar.HOUR_OF_DAY);
        mMinute = c.get(Calendar.MINUTE);

        // Launch Time Picker Dialog
        TimePickerDialog timePickerDialog = new TimePickerDialog(context,
                new TimePickerDialog.OnTimeSetListener() {

                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay,
                                          int minute) {
                        Integer hr = 0;
                        String hrFinal, minFinal;
                        Log.w("hourOfDay", String.valueOf(hourOfDay));
                        Log.w("minute", String.valueOf(minute));

                        if (hourOfDay <= 12) {
                            hr = hourOfDay;
                        } else {
                            hr = hourOfDay - 12;
                        }

                        if (hr < 10) {
                            hrFinal = "0" + hr;
                        } else {
                            hrFinal = String.valueOf(hr);
                        }

                        if (minute < 10) {
                            minFinal = "0" + minute;
                        } else {
                            minFinal = String.valueOf(minute);
                        }
                        String am_pm = (hourOfDay < 12) ? "AM" : "PM";
                        Log.e("hourOfDay-->>", String.valueOf(hr));
                        //  txtTime.setText(hourOfDay + ":" + minute);
                        finalListener.onReceiveResponse(hrFinal + ":" + minFinal + " " + am_pm);
                        finalListener.onTimeResponse(hourOfDay + ":" + minute);
                    }
                }, mHour, mMinute, false);
        timePickerDialog.show();

    }

    public static String formatDateToTodayYesterday(String date) {
        org.joda.time.DateTime dateTime = DateTimeFormat.forPattern("dd MMM yyyy").parseDateTime(date);
        org.joda.time.DateTime today = new org.joda.time.DateTime();
        org.joda.time.DateTime yesterday = today.minusDays(1);
        org.joda.time.DateTime twodaysago = today.minusDays(2);
        DateTime tomorrow = today.minusDays(-1);

        if (dateTime.toLocalDate().equals(today.toLocalDate())) {
            return "Today";
            //     return context.getString(R.string.today);
        } else if (dateTime.toLocalDate().equals(yesterday.toLocalDate())) {
            return "Yesterday";
            //    return context.getString(R.string.yesterday);
        } else {
            return date;
        }
    }

    public static String formatToYesterdayOrToday(String date) throws ParseException, java.text.ParseException {
        // Date dateTime = new SimpleDateFormat("EEE hh:mma MMM d, yyyy").parse(date);
        DateFormat utcFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX");
        utcFormat.setTimeZone(TimeZone.getTimeZone("IST"));
        DateFormat indianFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        utcFormat.setTimeZone(TimeZone.getTimeZone("Asia/Delhi"));
        Date timestamp = utcFormat.parse(date);

        Date dateTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(indianFormat.format(timestamp));

        Log.e("DATE_TIME", String.valueOf(dateTime));
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateTime);
        Calendar today = Calendar.getInstance();
        Calendar yesterday = Calendar.getInstance();
        yesterday.add(Calendar.DATE, -1);
        DateFormat timeFormatter = new SimpleDateFormat("hh:mma");

        if (calendar.get(Calendar.YEAR) == today.get(Calendar.YEAR) && calendar.get(Calendar.DAY_OF_YEAR) == today.get(Calendar.DAY_OF_YEAR)) {
            return "Today " /*+ timeFormatter.format(dateTime)*/;
        } else if (calendar.get(Calendar.YEAR) == yesterday.get(Calendar.YEAR) && calendar.get(Calendar.DAY_OF_YEAR) == yesterday.get(Calendar.DAY_OF_YEAR)) {
            return "Yesterday " /*+ timeFormatter.format(dateTime)*/;
        } else {
            return convertTimeStampToDate(date);
        }
        //  return indianFormat.format(timestamp);
    }

    public static void alert(Context context, String msg) {
        Dialog dialog = new Dialog(context);
        ((ViewGroup) dialog.getWindow().getDecorView()).getChildAt(0).startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.fade_in));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(R.layout.alert_dialog);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.round20);

        TextView title = dialog.findViewById(R.id.title);
        title.setText(R.string.app_name);

        TextView message = dialog.findViewById(R.id.message);
        message.setText(msg);

        View view = dialog.findViewById(R.id.viewCenter);
        view.setVisibility(View.GONE);

        TextView dialogButton = dialog.findViewById(R.id.okCenter);
        dialogButton.setVisibility(View.VISIBLE);
        dialogButton.setGravity(Gravity.CENTER_HORIZONTAL);
        dialogButton.setOnClickListener((View v) -> {
            if (msg.equals("Your Account is inactive")) {
                Intent intent = new Intent(context, SelectUserActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                context.startActivity(intent);
            } else if (msg.equals("Already respond on this order")) {
                if (context instanceof SellerItemDetailsActivity) {
                    Intent intent = new Intent(context, SellerDashboardActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    context.startActivity(intent);
                } else {
                    Intent intent = new Intent(context, BuyerDashboardActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    context.startActivity(intent);
                }
            }
//            else if(msg.equals("Already respond on this order")){
//                Intent intent = new Intent(context, BuyerDashboardActivity.class);
//                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
//                context.startActivity(intent);
//            }
            else {
                dialog.dismiss();
            }
        });
        Activity activity = (Activity) context;
        if (!(activity.isFinishing()))
            dialog.show();
    }

    public static void alertForTitle(Context context, String msg, String title) {
        Dialog dialog = new Dialog(context);
        ((ViewGroup) dialog.getWindow().getDecorView()).getChildAt(0).startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.fade_in));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(R.layout.alert_dialog);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.round20);

        TextView title1 = dialog.findViewById(R.id.title);
        title1.setText(title);

        TextView message = dialog.findViewById(R.id.message);
        message.setText(msg);

        View view = dialog.findViewById(R.id.viewCenter);
        view.setVisibility(View.GONE);

        TextView dialogButton = dialog.findViewById(R.id.okCenter);
        dialogButton.setVisibility(View.VISIBLE);
        dialogButton.setGravity(Gravity.CENTER_HORIZONTAL);
        dialogButton.setOnClickListener((View v) -> {

            dialog.dismiss();

        });
        dialog.show();
    }

    public static void onBackPressAlert(Context context, String msg) {
        Dialog dialog = new Dialog(context);
        ((ViewGroup) dialog.getWindow().getDecorView()).getChildAt(0).startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.fade_in));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setContentView(R.layout.alert_dialog);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.round20);

        TextView title = dialog.findViewById(R.id.title);
        title.setText(R.string.app_name);

        TextView message = dialog.findViewById(R.id.message);
        message.setText(msg);

        View view = dialog.findViewById(R.id.viewCenter);
        view.setVisibility(View.GONE);

        TextView dialogButton = dialog.findViewById(R.id.okCenter);
        dialogButton.setVisibility(View.VISIBLE);
        dialogButton.setGravity(Gravity.CENTER_HORIZONTAL);
        dialogButton.setOnClickListener((View v) -> {
            dialog.onBackPressed();
            ((Activity) context).onBackPressed();
        });
        dialog.show();
    }

    public static void showDialog(Context context, String msg, Intent intent) {
        Dialog dialog = new Dialog(context);
        ((ViewGroup) dialog.getWindow().getDecorView()).getChildAt(0).startAnimation(AnimationUtils.loadAnimation(context, android.R.anim.fade_in));
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setContentView(R.layout.alert_dialog);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.round20);

        TextView title = dialog.findViewById(R.id.title);
        title.setText(R.string.app_name);

        TextView message = dialog.findViewById(R.id.message);
        message.setText(msg);

        View view = dialog.findViewById(R.id.viewCenter);
        view.setVisibility(View.GONE);

        TextView dialogButton = dialog.findViewById(R.id.okCenter);
        dialogButton.setVisibility(View.VISIBLE);
        dialogButton.setGravity(Gravity.CENTER_HORIZONTAL);
        dialogButton.setOnClickListener(v -> {
            context.startActivity(intent);
            dialog.dismiss();
        });
        dialog.show();
    }

    public static String getLocaleStringResource(Locale requestedLocale, int resourceId, Context context) {
        String result;
        // use latest api
        Configuration config = new Configuration(context.getResources().getConfiguration());
        config.setLocale(requestedLocale);
        result = context.createConfigurationContext(config).getText(resourceId).toString();

        return result;
    }

    public static void logout(Context context) {
        String authToken = Preferences.getStringPreference(context, PrefEntity.DEVICE_TOKEN);
        Dialog dialog = new Dialog(context);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(R.layout.alert_dialog);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.round20);

        TextView title = dialog.findViewById(R.id.title);
        title.setText(R.string.app_name);

        TextView message = dialog.findViewById(R.id.message);
        message.setText(R.string.are_you_logout);

        TextView dialogButton = dialog.findViewById(R.id.okRight);
        dialogButton.setVisibility(View.VISIBLE);
        dialogButton.setOnClickListener(v -> {
            Preferences.removeAllPreference(context);
            Preferences.removePreference(context, PrefEntity.IS_LOGIN);
            Intent a = new Intent(context, SelectUserActivity.class);
            a.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            Preferences.setStringPreference(context, PrefEntity.DEVICE_TOKEN, authToken);
            context.startActivity(a);
            dialog.dismiss();
        });
        TextView cancel = dialog.findViewById(R.id.cancelDialog);
        cancel.setVisibility(View.VISIBLE);
        cancel.setOnClickListener(v -> {
            dialog.dismiss();
        });
        dialog.show();
    }

    public static String generateRandomNumber(Integer digit) {
        Random r = new Random();
        String count;
        count = "%0" + digit + "d";

        String randomNumber = String.format(count, (Object) Integer.valueOf(r.nextInt(1001)));
        Log.e("RandomNo-", randomNumber);
        System.out.println(randomNumber);
        return randomNumber;
    }

    public static Integer charCheck(char input_char) {
        // CHECKING FOR ALPHABET

        //Status 1 = EMAIL
        //Status 2 = PHONE


        Integer status = null;
        if ((input_char >= 65 && input_char <= 90) || (input_char >= 97 && input_char <= 122)) {
            System.out.println(" Alphabet ");
            status = 1;
            // CHECKING FOR DIGITS
        } else if (input_char >= 48 && input_char <= 57) {
            System.out.println(" Digit ");
            status = 2;
        }
        return status;
    }

    public static String convertTimeStampToDate(String date) {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX");
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM yyyy");
        Date dateTimeStamp = null;
        try {
            dateTimeStamp = inputFormat.parse(date);
        } catch (java.text.ParseException e) {
            e.printStackTrace();
        }
        String formattedDate = outputFormat.format(dateTimeStamp);
        System.out.println(formattedDate); // prints 10-04-2018

        return formattedDate;
    }

    public static String convertTimeStampToTime(String date) {


        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX");
        SimpleDateFormat outputFormat = new SimpleDateFormat("hh:mm a");
        Date dateTimeStamp = null;

        try {
            dateTimeStamp = inputFormat.parse(date);
        } catch (java.text.ParseException e) {
            e.printStackTrace();
        }

        String formattedDate = null;
        if (dateTimeStamp != null) {
            formattedDate = outputFormat.format(dateTimeStamp);
        }
        System.out.println(formattedDate); // prints 10-04-2018

        return formattedDate;
    }

    public static String convertTimeStampToDate2(String date) {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MM-yyyy");
        Date dateTimeStamp = null;
        try {
            dateTimeStamp = inputFormat.parse(date);
        } catch (java.text.ParseException e) {
            e.printStackTrace();
        }
        String formattedDate = outputFormat.format(dateTimeStamp);
        System.out.println(formattedDate); // prints 10-04-2018

        return formattedDate;
    }

    public static String convertTimeStampToTime2(String date, String pattern) {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        SimpleDateFormat outputFormat = new SimpleDateFormat(pattern);
        Date dateTimeStamp = null;
        try {
            dateTimeStamp = inputFormat.parse(date);
        } catch (java.text.ParseException e) {
            e.printStackTrace();
        }
        String formattedDate = outputFormat.format(dateTimeStamp);
        System.out.println(formattedDate); // prints 10-04-2018

        return formattedDate;
    }

    public static void clearFragmentStrack(FragmentManager manager) {
        if (manager.getBackStackEntryCount() > 0) {
            FragmentManager.BackStackEntry first = manager.getBackStackEntryAt(0);
            manager.popBackStack(first.getId(), FragmentManager.POP_BACK_STACK_INCLUSIVE);
        }

    }

    private static void dispatchTakePictureIntent(Fragment fragmentContext, Context context) {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(context.getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile(context);
            } catch (IOException ex) {
                // Error occurred while creating the File
            }
            // Continue only if the File was successfully created
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(context, "com.ripenapps.yiddiy.Utilities.GenericFileProvider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                fragmentContext.startActivityForResult(takePictureIntent, IMAGE_ADAPTER_REQUEST_CODE_CAMERA);
            }
        }
    }

    private static File createImageFile(Context context) throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,   /*prefix */
                ".jpg",        /*  suffix */
                storageDir       /*directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        cameraPhotoPath = image.getAbsolutePath();

        return image;
    }

    public static Uri getImageUri(Context context, Bitmap inImage) {
        String path;
        try {
            path = MediaStore.Images.Media.insertImage(context.getContentResolver(), inImage, "ListItt" + System.currentTimeMillis(), null);
        } catch (Exception e) {
            return null;
        }
        return Uri.parse(path);
    }

    public static String getRealPathFromUri(Context context, Uri contentUri) {
        Cursor cursor = null;
        try {
            String[] proj = {MediaStore.Images.Media.DATA};
            cursor = context.getContentResolver().query(contentUri, proj, null, null, null);
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
            cursor.moveToFirst();
            return cursor.getString(column_index);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    public static void DownloadFile(Context context, String URL, String fileName, String fileNameExtension) {
        Log.w("URL-->", URL);
        DownloadManager downloadmanager = (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
        Uri uri = Uri.parse(URL);
        DownloadManager.Request request = new DownloadManager.Request(uri);
        request.setTitle(fileName);
        request.setDescription("Downloading");
        request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOCUMENTS, fileName);

        request.setAllowedNetworkTypes(
                DownloadManager.Request.NETWORK_WIFI
                        | DownloadManager.Request.NETWORK_MOBILE)
                .setAllowedOverRoaming(false).setTitle(fileName)
                .setDestinationInExternalPublicDir(Environment.DIRECTORY_DOCUMENTS, fileNameExtension);
        downloadmanager.enqueue(request);
        Toast.makeText(context, "Downloading File", //To notify the Client that the file is being downloaded
                Toast.LENGTH_LONG).show();
    }

    public static void foldername(Context context) {
        String Path = Environment.getExternalStorageDirectory().getPath() + "JanaMarines";
        Toast.makeText(context, "" + Path, Toast.LENGTH_SHORT).show();
        File FPath = new File(Path);
        if (!FPath.exists()) {
            if (!FPath.mkdir()) {
                Toast.makeText(context, "Problem Creating Image folder", Toast.LENGTH_SHORT).show();
            } else
                Toast.makeText(context, Path + " can be created.", Toast.LENGTH_SHORT).show();
        }
    }

    public static void startAnActivity(Context context, Class activity) {
        Intent intent = new Intent(context, activity);
        context.startActivity(intent);
    }

    public static File createFileSmall(String path, Context context) {
        Bitmap bitmap = ImageUtils.getInstant().getCompressedBitmap(path);
        String realPath = CommonUtils.getRealPathFromUri(context, CommonUtils.getImageUri(context, bitmap));
        //return storeImage(context, bitmap);
        return new File(realPath);
    }


    public static File storeImage(Context context, Bitmap image) {
        File pictureFile = null;
        pictureFile = getOutputMediaFile(context);
        try {
            FileOutputStream fos = new FileOutputStream(pictureFile);
            image.compress(Bitmap.CompressFormat.JPEG, 90, fos);
            fos.close();
        } catch (Exception e) {
//            Log.d(TAG, "File not found: " + e.getMessage());
        } /*catch (IOException e) {
//            Log.d(TAG, "Error accessing file: " + e.getMessage());
        }*/
        return pictureFile;
    }

    private static File getOutputMediaFile(Context context) {
        // To be safe, you should check that the SDCard is mounted
        // using Environment.getExternalStorageState() before doing this.
        File mediaStorageDir = new File(Environment.getExternalStorageDirectory()
                + "/Android/data/"
                + context.getPackageName()
                + "/Files");

        // This location works best if you want the created images to be shared
        // between applications and persist after your app has been uninstalled.

        // Create the storage directory if it does not exist
        if (!mediaStorageDir.exists()) {
            if (!mediaStorageDir.mkdirs()) {
                return null;
            }
        }
        // Create a media file name
        String timeStamp = new SimpleDateFormat("ddMMyyyy_HHmm").format(new Date());
        File mediaFile;

        Random rand = new Random();
        int i = rand.nextInt(10000);
        String mImageName = "Unfazed" + i + System.currentTimeMillis() + timeStamp + ".jpg";

        mediaFile = new File(mediaStorageDir.getPath() + File.separator + mImageName);

        return mediaFile;
    }


    public static void replaceFragment(FragmentManager childFragmentManager, Fragment fragment) {
        childFragmentManager.beginTransaction().replace(R.id.fragment_container, fragment).commit();
    }


    public interface CalenderResponseListener<T> {
        void onReceiveResponse(T response);

        void onTimeResponse(T response);

        void onDateTimeStamp(T response);
    }

    public static String getRealPathFromURI(Context context, Uri contentURI) {
        Cursor cursor = context.getContentResolver().query(contentURI, null, null, null, null);
        if (cursor == null) {
            return contentURI.getPath();
        } else {
            cursor.moveToFirst();
            int idx = cursor.getColumnIndex(MediaStore.Images.ImageColumns.DATA);
            return cursor.getString(idx);
        }
    }
}