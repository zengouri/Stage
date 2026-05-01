<?php

namespace App\Http\Controllers;

abstract class Controller
{
  public function store(Request $request)
{
    $path = $request->file('document')->store('documents');

    Demande::create([
        'user_id' => auth()->id(),
        'statut' => 'en_attente'
    ]);

    return redirect('/demande/status');
}
}
