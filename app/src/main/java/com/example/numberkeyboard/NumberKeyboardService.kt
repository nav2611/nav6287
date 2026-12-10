<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:background="#212125"
    android:padding="6dp">

    <!-- Counter display -->
    <TextView
        android:id="@+id/counterDisplay"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:gravity="center"
        android:textColor="#FFFFFF"
        android:textSize="22sp"
        android:textStyle="bold"
        android:paddingBottom="6dp"
        android:text="100000" />

    <!-- Type / Auto / Speed controls -->
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="horizontal"
        android:paddingBottom="6dp">

        <Button
            android:id="@+id/btnType"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:layout_margin="2dp"
            android:text="Type ▶" />

        <Button
            android:id="@+id/btnAuto"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:layout_margin="2dp"
            android:text="Auto ▶" />

        <Button
            android:id="@+id/btnSpeed"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:layout_margin="2dp"
            android:textSize="12sp"
            android:text="Speed: 1x" />

    </LinearLayout>

    <!-- Standard number pad, 3 columns -->
    <GridLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:columnCount="3"
        android:rowCount="4">

        <Button android:id="@+id/btn1" style="@style/KeyButton" android:text="1" />
        <Button android:id="@+id/btn2" style="@style/KeyButton" android:text="2" />
        <Button android:id="@+id/btn3" style="@style/KeyButton" android:text="3" />

        <Button android:id="@+id/btn4" style="@style/KeyButton" android:text="4" />
        <Button android:id="@+id/btn5" style="@style/KeyButton" android:text="5" />
        <Button android:id="@+id/btn6" style="@style/KeyButton" android:text="6" />

        <Button android:id="@+id/btn7" style="@style/KeyButton" android:text="7" />
        <Button android:id="@+id/btn8" style="@style/KeyButton" android:text="8" />
        <Button android:id="@+id/btn9" style="@style/KeyButton" android:text="9" />

        <Button android:id="@+id/btnSwitch" style="@style/KeyButton" android:text="🌐" />
        <Button android:id="@+id/btn0" style="@style/KeyButton" android:text="0" />
        <Button android:id="@+id/btnBackspace" style="@style/KeyButton" android:text="⌫" />

    </GridLayout>

</LinearLayout>
