import { Injectable, inject } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import { Observable } from 'rxjs';
import {GameMin, GameDetails} from './game-data';

@Injectable({
  providedIn: 'root',
})
export class GameService {
  private http = inject(HttpClient)
  private apiUrl = "http://localhost:8080/games"

  findAll() : Observable<GameMin[]> {
    return this.http.get<GameMin[]>(this.apiUrl)
  }

  findById(id : number) : Observable<GameDetails> {
    const endpoint = `${this.apiUrl}/${id}`
    return this.http.get<GameDetails>(endpoint)
  }
}
